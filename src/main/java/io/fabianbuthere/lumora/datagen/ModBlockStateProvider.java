package io.fabianbuthere.lumora.datagen;

import io.fabianbuthere.lumora.Lumora;
import io.fabianbuthere.lumora.block.ModBlocks;
import io.fabianbuthere.lumora.block.custom.BurningCandleBlock;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Lumora.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlock(ModBlocks.WAX_PILE.get(), models().getExistingFile(modLoc("block/wax_pile")));

        burningCandleBlock(ModBlocks.LARGE_CANDLE.get(), "large_candle");
        for (var entry : ModBlocks.COLORED_LARGE_CANDLES) {
            burningCandleBlock(entry.getA().get(), ForgeRegistries.BLOCKS.getKey(entry.getA().get()).getPath());
        }

        burningCandleBlock(ModBlocks.HONEY_SCENTED_CANDLE.get(), "honey_scented_candle");
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }

    public void simpleBlockItem(Block block, ModelFile model) {
        itemModels().getBuilder(ForgeRegistries.BLOCKS.getKey(block).getPath()).parent(model);
    }

    /**
     * Create block models for a burning candle that change with the burn level (0..3).
     * Expects textures named: block/<baseName>_burn_0 ... block/<baseName>_burn_3
     */
    public void burningCandleBlock(Block block, String baseName) {
        ModelFile[] models = new ModelFile[4];
        ModelFile[] modelsLit = new ModelFile[4];
        for (int i = 0; i < 4; i++) {
            // parent is shared template: template_candle_height_<n> and template_candle_height_<n>_lit
            models[i] = models().withExistingParent(baseName + "_height_" + i,
                    modLoc("block/template_candle_height_" + i))
                    .texture("particle", modLoc("block/" + baseName + "_height_" + i))
                    .texture("all", modLoc("block/" + baseName + "_height_" + i));

            modelsLit[i] = models().withExistingParent(baseName + "_height_" + i + "_lit",
                    modLoc("block/template_candle_height_" + i))
                    .texture("all", modLoc("block/" + baseName + "_height_" + i + "_lit"))
                    .texture("particle", modLoc("block/" + baseName + "_height_" + i + "_lit"));
        }

        getVariantBuilder(block).forAllStates(state -> {
            int burn = state.getValue(BurningCandleBlock.BURN_LEVEL);
            boolean lit = state.getValue(BurningCandleBlock.LIT);
            return ConfiguredModel.builder().modelFile(lit ? modelsLit[burn] : models[burn]).build();
        });
    }
}
