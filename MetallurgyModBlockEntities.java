package net.mcreator.metallurgy.init;

import net.mcreator.metallurgy.MetallurgyMod;
import net.mcreator.metallurgy.block.entity.AlloyFurnaceBlockEntity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class MetallurgyModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> REGISTRY =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MetallurgyMod.MODID);

    public static final RegistryObject<BlockEntityType<AlloyFurnaceBlockEntity>> ALLOY_FURNACE =
            REGISTRY.register("alloy_furnace",
                    () -> BlockEntityType.Builder.of(
                            AlloyFurnaceBlockEntity::new,
                            MetallurgyModBlocks.ALLOY_FURNACE.get()
                    ).build(null)
            );
}
