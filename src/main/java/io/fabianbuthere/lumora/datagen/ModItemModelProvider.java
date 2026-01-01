package io.fabianbuthere.lumora.datagen;

import io.fabianbuthere.lumora.Lumora;
import io.fabianbuthere.lumora.block.ModBlocks;
import io.fabianbuthere.lumora.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Lumora.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(ModItems.BEESWAX);
        simpleItem(ModItems.CANDLE_WAX);

        withExistingParent("wax_pile", new ResourceLocation("item/generated"))
                .texture("layer0", modLoc("block/wax_pile"));

        simpleBlockItem(ModBlocks.LARGE_CANDLE);
        for (var entry : ModBlocks.COLORED_LARGE_CANDLES) {
            simpleBlockItem(entry.getA());
        }

        simpleBlockItem(ModBlocks.HONEY_SCENTED_CANDLE);
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(), new ResourceLocation("item/generated"))
                .texture("layer0", new ResourceLocation(Lumora.MOD_ID, "item/" + item.getId().getPath()));
    }

    private ItemModelBuilder simpleBlockItem(RegistryObject<Block> blockReg) {
        ResourceLocation id = blockReg.getId();
        return withExistingParent(id.getPath(), new ResourceLocation("item/generated"))
                .texture("layer0", new ResourceLocation(Lumora.MOD_ID, "item/" + id.getPath()));
    }

}
