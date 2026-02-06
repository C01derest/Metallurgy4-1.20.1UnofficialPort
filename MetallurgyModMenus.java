package net.mcreator.metallurgy.init;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.network.IContainerFactory;
import net.minecraftforge.common.extensions.IForgeMenuType;

import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;

import net.mcreator.metallurgy.MetallurgyMod;
import net.mcreator.metallurgy.world.inventory.AlloyerGuiMenu;
import net.mcreator.metallurgy.block.entity.AlloyFurnaceBlockEntity;

public class MetallurgyModMenus {

	public static final DeferredRegister<MenuType<?>> REGISTRY =
			DeferredRegister.create(ForgeRegistries.MENU_TYPES, MetallurgyMod.MODID);

	public static final RegistryObject<MenuType<AlloyerGuiMenu>> ALLOYER_GUI =
			REGISTRY.register("alloyer_gui",
					() -> IForgeMenuType.create(
							(windowId, inv, data) -> {

								BlockPos pos = data.readBlockPos();
								Level level = inv.player.level();

								if (!(level.getBlockEntity(pos) instanceof AlloyFurnaceBlockEntity be)) {
									return null;
								}

								return new AlloyerGuiMenu(
										windowId,
										inv,
										be,
										be.getData()
								);
							}
					)
			);
}
