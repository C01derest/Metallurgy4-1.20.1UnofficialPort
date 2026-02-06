package net.mcreator.metallurgy;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.util.thread.SidedThreadGroups;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.FriendlyByteBuf;

import net.mcreator.metallurgy.init.MetallurgyModTabs;
import net.mcreator.metallurgy.init.MetallurgyModMenus;
import net.mcreator.metallurgy.init.MetallurgyModItems;
import net.mcreator.metallurgy.init.MetallurgyModBlocks;
import net.mcreator.metallurgy.init.MetallurgyModBlockEntities;
import net.mcreator.metallurgy.init.MetallurgyModRecipeTypes; // ✅ REQUIRED

import java.util.function.Supplier;
import java.util.function.Function;
import java.util.function.BiConsumer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.AbstractMap;

@Mod("metallurgy")
public class MetallurgyMod {
	public static final Logger LOGGER = LogManager.getLogger(MetallurgyMod.class);
	public static final String MODID = "metallurgy";

	public MetallurgyMod(FMLJavaModLoadingContext context) {
		MinecraftForge.EVENT_BUS.register(this);

		IEventBus bus = context.getModEventBus();

		// 🔹 REGISTRIES
		MetallurgyModBlocks.REGISTRY.register(bus);
		MetallurgyModBlockEntities.REGISTRY.register(bus);
		MetallurgyModItems.REGISTRY.register(bus);
		MetallurgyModTabs.REGISTRY.register(bus);
		MetallurgyModMenus.REGISTRY.register(bus);

		// 🔥 THIS WAS MISSING — FIXES alloying crash
		MetallurgyModRecipeTypes.register(bus);
	}

	/* ---------------- NETWORKING ---------------- */

	private static final String PROTOCOL_VERSION = "1";
	public static final SimpleChannel PACKET_HANDLER =
			NetworkRegistry.newSimpleChannel(
					new ResourceLocation(MODID, MODID),
					() -> PROTOCOL_VERSION,
					PROTOCOL_VERSION::equals,
					PROTOCOL_VERSION::equals
			);

	private static int messageID = 0;

	public static <T> void addNetworkMessage(
			Class<T> messageType,
			BiConsumer<T, FriendlyByteBuf> encoder,
			Function<FriendlyByteBuf, T> decoder,
			BiConsumer<T, Supplier<NetworkEvent.Context>> messageConsumer
	) {
		PACKET_HANDLER.registerMessage(messageID++, messageType, encoder, decoder, messageConsumer);
	}

	/* ---------------- SERVER WORK QUEUE ---------------- */

	private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> workQueue =
			new ConcurrentLinkedQueue<>();

	public static void queueServerWork(int tick, Runnable action) {
		if (Thread.currentThread().getThreadGroup() == SidedThreadGroups.SERVER) {
			workQueue.add(new AbstractMap.SimpleEntry<>(action, tick));
		}
	}

	@SubscribeEvent
	public void tick(TickEvent.ServerTickEvent event) {
		if (event.phase == TickEvent.Phase.END) {
			List<AbstractMap.SimpleEntry<Runnable, Integer>> actions = new ArrayList<>();

			workQueue.forEach(work -> {
				work.setValue(work.getValue() - 1);
				if (work.getValue() == 0)
					actions.add(work);
			});

			actions.forEach(e -> e.getKey().run());
			workQueue.removeAll(actions);
		}
	}
}
