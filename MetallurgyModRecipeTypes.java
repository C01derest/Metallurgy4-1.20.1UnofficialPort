package net.mcreator.metallurgy.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import net.mcreator.metallurgy.MetallurgyMod;
import net.mcreator.metallurgy.recipe.AlloyRecipe;
import net.mcreator.metallurgy.recipe.AlloyRecipeSerializer;

public class MetallurgyModRecipeTypes {

    /* ---------------- REGISTERS ---------------- */

    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, MetallurgyMod.MODID);

    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(ForgeRegistries.RECIPE_TYPES, MetallurgyMod.MODID);

    /* ---------------- ALLOYING ---------------- */

    public static final RegistryObject<RecipeSerializer<AlloyRecipe>> ALLOYING_SERIALIZER =
            SERIALIZERS.register(
                    "alloy",
                    AlloyRecipeSerializer::new
            );

    public static final RegistryObject<RecipeType<AlloyRecipe>> ALLOYING =
            TYPES.register(
                    "alloy",
                    () -> new RecipeType<>() {
                        @Override
                        public String toString() {
                            return new ResourceLocation(MetallurgyMod.MODID, "alloy").toString();
                        }
                    }
            );

    /* ---------------- INIT ---------------- */

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }
}
