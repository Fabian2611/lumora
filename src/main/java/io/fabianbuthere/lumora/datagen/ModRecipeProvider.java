package io.fabianbuthere.lumora.datagen;

import io.fabianbuthere.lumora.block.ModBlocks;
import io.fabianbuthere.lumora.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ModItems.BEESWAX.get(), 3)
                .requires(Items.HONEYCOMB, 3)
                .requires(Items.POTION, 1)
                .unlockedBy("has_honeycomb", has(Items.HONEYCOMB))
                .save(pWriter);

        SimpleCookingRecipeBuilder.smoking(
                Ingredient.of(ModItems.BEESWAX.get()),
                RecipeCategory.DECORATIONS,
                ModItems.CANDLE_WAX.get(),
                0.35f,
                100)
                .unlockedBy("honeycomb", has(Items.HONEYCOMB))
        .save(pWriter, "smoking/candle_wax_from_honeycomb");

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModBlocks.LARGE_CANDLE.get())
                .define('#', ModItems.CANDLE_WAX.get())
                .define('S', Items.STRING)
                .pattern(" S ")
                .pattern(" # ")
                .pattern(" # ")
                .unlockedBy("has_candle_wax", has(ModItems.CANDLE_WAX.get()));

        for (var entry : ModBlocks.COLORED_LARGE_CANDLES) {
            ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, entry.getA().get())
                    .requires(ModBlocks.LARGE_CANDLE.get())
                    .requires(entry.getB())
                    .unlockedBy("has_large_candle", has(ModBlocks.LARGE_CANDLE.get()))
                    .save(pWriter);
        }
    }
}
