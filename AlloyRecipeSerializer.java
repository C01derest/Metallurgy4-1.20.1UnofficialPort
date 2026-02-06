package net.mcreator.metallurgy.recipe;

import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;

public class AlloyRecipeSerializer implements RecipeSerializer<AlloyRecipe> {

    @Override
    public AlloyRecipe fromJson(ResourceLocation recipeId, JsonObject json) {

        Ingredient inputA = Ingredient.fromJson(
                GsonHelper.getAsJsonObject(json, "inputA")
        );
        Ingredient inputB = Ingredient.fromJson(
                GsonHelper.getAsJsonObject(json, "inputB")
        );

        int countA = GsonHelper.getAsInt(json, "countA", 1);
        int countB = GsonHelper.getAsInt(json, "countB", 1);

        String resultString = GsonHelper.getAsString(json, "result");
        ResourceLocation resultId = ResourceLocation.tryParse(resultString);

        if (resultId == null) {
            throw new IllegalStateException("Invalid result item id: " + resultString);
        }

        Item resultItem = ForgeRegistries.ITEMS.getValue(resultId);
        if (resultItem == null) {
            throw new IllegalStateException("Alloy recipe result item does not exist: " + resultId);
        }

        int resultCount = GsonHelper.getAsInt(json, "resultCount", 1);
        ItemStack resultStack = new ItemStack(resultItem, resultCount);

        int smeltTime = GsonHelper.getAsInt(json, "smeltTime", 200);

        return new AlloyRecipe(
                recipeId,
                inputA,
                countA,
                inputB,
                countB,
                resultStack,
                smeltTime
        );
    }

    @Nullable
    @Override
    public AlloyRecipe fromNetwork(ResourceLocation recipeId, FriendlyByteBuf buffer) {

        Ingredient inputA = Ingredient.fromNetwork(buffer);
        int countA = buffer.readInt();

        Ingredient inputB = Ingredient.fromNetwork(buffer);
        int countB = buffer.readInt();

        ItemStack result = buffer.readItem();
        int smeltTime = buffer.readInt();

        return new AlloyRecipe(
                recipeId,
                inputA,
                countA,
                inputB,
                countB,
                result,
                smeltTime
        );
    }

    @Override
    public void toNetwork(FriendlyByteBuf buffer, AlloyRecipe recipe) {

        recipe.getInputA().toNetwork(buffer);
        buffer.writeInt(recipe.getCountA());

        recipe.getInputB().toNetwork(buffer);
        buffer.writeInt(recipe.getCountB());

        buffer.writeItem(recipe.getResult());
        buffer.writeInt(recipe.getSmeltTime());
    }
}
