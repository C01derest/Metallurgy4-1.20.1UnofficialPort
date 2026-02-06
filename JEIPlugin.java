package net.mcreator.metallurgy.client.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.mcreator.metallurgy.MetallurgyMod;
import net.mcreator.metallurgy.init.MetallurgyModBlocks;
import net.mcreator.metallurgy.init.MetallurgyModRecipeTypes;
import net.mcreator.metallurgy.recipe.AlloyRecipe;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.util.List;

@JeiPlugin
public class JEIPlugin implements IModPlugin {

    private static final ResourceLocation UID =
            new ResourceLocation(MetallurgyMod.MODID, "jei_plugin");

    @Override
    public ResourceLocation getPluginUid() {
        return UID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(
                new AlloyingRecipeCategory(
                        registration.getJeiHelpers().getGuiHelper()
                )
        );
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        if (Minecraft.getInstance().level == null) return;

        List<AlloyRecipe> recipes =
                Minecraft.getInstance().level.getRecipeManager()
                        .getAllRecipesFor(MetallurgyModRecipeTypes.ALLOYING.get());

        registration.addRecipes(AlloyingRecipeCategory.TYPE, recipes);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(
                new ItemStack(MetallurgyModBlocks.ALLOY_FURNACE.get()),
                AlloyingRecipeCategory.TYPE
        );
    }
}
