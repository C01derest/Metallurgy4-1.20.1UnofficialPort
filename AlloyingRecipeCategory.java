package net.mcreator.metallurgy.client.jei;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.drawable.IDrawableStatic;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.mcreator.metallurgy.MetallurgyMod;
import net.mcreator.metallurgy.init.MetallurgyModBlocks;
import net.mcreator.metallurgy.recipe.AlloyRecipe;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class AlloyingRecipeCategory implements IRecipeCategory<AlloyRecipe> {

    public static final ResourceLocation UID =
            new ResourceLocation(MetallurgyMod.MODID, "alloying");

    public static final RecipeType<AlloyRecipe> TYPE =
            new RecipeType<>(UID, AlloyRecipe.class);

    private static final ResourceLocation TEXTURE =
            new ResourceLocation(MetallurgyMod.MODID, "textures/gui/alloyer_gui.png");

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawableAnimated progressArrow;

    public AlloyingRecipeCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createDrawable(TEXTURE, 0, 0, 176, 85);

        this.icon = guiHelper.createDrawableIngredient(
                VanillaTypes.ITEM_STACK,
                new ItemStack(MetallurgyModBlocks.ALLOY_FURNACE.get())
        );

        IDrawableStatic arrow =
                guiHelper.createDrawable(TEXTURE, 176, 0, 24, 17);

        this.progressArrow =
                guiHelper.createAnimatedDrawable(
                        arrow,
                        200,
                        IDrawableAnimated.StartDirection.LEFT,
                        false
                );
    }

    @Override
    public RecipeType<AlloyRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.metallurgy.alloying");
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(
            IRecipeLayoutBuilder builder,
            AlloyRecipe recipe,
            IFocusGroup focuses
    ) {
        builder.addSlot(RecipeIngredientRole.INPUT, 44, 35)
                .addIngredients(recipe.getIngredients().get(0));

        builder.addSlot(RecipeIngredientRole.INPUT, 62, 35)
                .addIngredients(recipe.getIngredients().get(1));

        builder.addSlot(RecipeIngredientRole.OUTPUT, 116, 35)
                .addItemStack(recipe.getResult());
    }

    @Override
    public void draw(
            AlloyRecipe recipe,
            IRecipeSlotsView slots,
            GuiGraphics graphics,
            double mouseX,
            double mouseY
    ) {
        progressArrow.draw(graphics, 79, 34);
    }
}
