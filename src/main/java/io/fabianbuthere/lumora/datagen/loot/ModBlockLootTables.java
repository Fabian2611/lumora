package io.fabianbuthere.lumora.datagen.loot;

import io.fabianbuthere.lumora.block.ModBlocks;
import io.fabianbuthere.lumora.item.ModItems;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockLootTables extends BlockLootSubProvider {
    public ModBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        dropOther(ModBlocks.WAX_PILE.get(), ModItems.CANDLE_WAX.get());

        dropSelf(ModBlocks.LARGE_CANDLE.get());
        for (var entry : ModBlocks.COLORED_LARGE_CANDLES) {
            dropSelf(entry.getA().get());
        }

        dropSelf(ModBlocks.HONEY_SCENTED_CANDLE.get());
    }

    @Override
    @MethodsReturnNonnullByDefault protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
}
