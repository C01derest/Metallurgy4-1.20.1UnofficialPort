package net.mcreator.metallurgy.recipe;

import net.mcreator.metallurgy.init.MetallurgyModRecipeTypes;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public class AlloyRecipe implements Recipe<Container> {

    private final ResourceLocation id;
    private final Ingredient inputA;
    private final Ingredient inputB;
    private final int countA;
    private final int countB;
    private final ItemStack result;
    private final int smeltTime;

    public AlloyRecipe(
            ResourceLocation id,
            Ingredient inputA,
            int countA,
            Ingredient inputB,
            int countB,
            ItemStack result,
            int smeltTime
    ) {
        this.id = id;
        this.inputA = inputA;
        this.inputB = inputB;
        this.countA = countA;
        this.countB = countB;
        this.result = result;
        this.smeltTime = smeltTime;
    }

    /* ================= RECIPE LOGIC ================= */

    @Override
    public boolean matches(Container container, Level level) {
        if (container.getContainerSize() < 2) return false;

        ItemStack a = container.getItem(0);
        ItemStack b = container.getItem(1);

        if (a.isEmpty() || b.isEmpty()) return false;

        boolean normal =
                inputA.test(a) && a.getCount() >= countA &&
                        inputB.test(b) && b.getCount() >= countB;

        boolean swapped =
                inputA.test(b) && b.getCount() >= countA &&
                        inputB.test(a) && a.getCount() >= countB;

        return normal || swapped;
    }

    @Override
    public ItemStack assemble(Container container, RegistryAccess access) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess access) {
        return result.copy();
    }

    /* ================= FORGE REQUIRED ================= */

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MetallurgyModRecipeTypes.ALLOYING_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return MetallurgyModRecipeTypes.ALLOYING.get();
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return NonNullList.of(Ingredient.EMPTY, inputA, inputB);
    }

    /* ================= GETTERS ================= */

    public Ingredient getInputA() {
        return inputA;
    }

    public Ingredient getInputB() {
        return inputB;
    }

    public int getCountA() {
        return countA;
    }

    public int getCountB() {
        return countB;
    }

    public int getSmeltTime() {
        return smeltTime;
    }

    public ItemStack getResult() {
        return result.copy();
    }
}
