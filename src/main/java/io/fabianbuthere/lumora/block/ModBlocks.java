package io.fabianbuthere.lumora.block;

import io.fabianbuthere.lumora.Lumora;
import io.fabianbuthere.lumora.block.custom.BurningCandleBlock;
import io.fabianbuthere.lumora.block.custom.ScentedCandleBlock;
import io.fabianbuthere.lumora.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import oshi.util.tuples.Pair;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Lumora.MOD_ID);

    public static final RegistryObject<Block> WAX_PILE = registerBlock("wax_pile",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.REDSTONE_WIRE)
                    .noCollission().isViewBlocking((s, l, p) -> false)
                    .isValidSpawn((s, l, p, e) -> false)
                    .isSuffocating((s, l, p) -> false)
                    .isRedstoneConductor((s, l, p) -> false)
            ) {

                static final VoxelShape SHAPE = Block.box(3.0F, 0.0F, 3.0F, 13.0F, 1.0F, 13.0F);

                @Override
                public boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
                    return true;
                }

                @Override
                public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
                    return SHAPE;
                }

                @Override
                public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
                    BlockPos below = pos.below();
                    return level.getBlockState(below).isFaceSturdy(level, below, Direction.UP);
                }

                @Override
                public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
                                              LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
                    if (direction == Direction.DOWN && !canSurvive(state, level, pos)) {
                        return Blocks.AIR.defaultBlockState();
                    }
                    return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
                }

                @Override
                public BlockState getStateForPlacement(BlockPlaceContext ctx) {
                    return canSurvive(defaultBlockState(), ctx.getLevel(), ctx.getClickedPos())
                            ? defaultBlockState()
                            : null;
                }
            });

    public static final RegistryObject<Block> LARGE_CANDLE = registerBlock("large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> BLACK_LARGE_CANDLE = registerBlock("black_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> BLUE_LARGE_CANDLE = registerBlock("blue_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> BROWN_LARGE_CANDLE = registerBlock("brown_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> CYAN_LARGE_CANDLE = registerBlock("cyan_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> GRAY_LARGE_CANDLE = registerBlock("gray_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> GREEN_LARGE_CANDLE = registerBlock("green_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> LIGHT_BLUE_LARGE_CANDLE = registerBlock("light_blue_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> LIGHT_GRAY_LARGE_CANDLE = registerBlock("light_gray_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> LIME_LARGE_CANDLE = registerBlock("lime_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> MAGENTA_LARGE_CANDLE = registerBlock("magenta_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> ORANGE_LARGE_CANDLE = registerBlock("orange_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> PINK_LARGE_CANDLE = registerBlock("pink_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> PURPLE_LARGE_CANDLE = registerBlock("purple_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> RED_LARGE_CANDLE = registerBlock("red_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> WHITE_LARGE_CANDLE = registerBlock("white_large_candle",
            BurningCandleBlock::new);
    public static final RegistryObject<Block> YELLOW_LARGE_CANDLE = registerBlock("yellow_large_candle",
            BurningCandleBlock::new);

    public static final RegistryObject<Block> HONEY_SCENTED_CANDLE = registerBlock("honey_scented_candle",
            () -> new ScentedCandleBlock(MobEffects.MOVEMENT_SPEED));


    public static final Pair<RegistryObject<Block>, Item>[] COLORED_LARGE_CANDLES = new Pair[]{
            new Pair<>(BLACK_LARGE_CANDLE, Items.BLACK_DYE),
            new Pair<>(BLUE_LARGE_CANDLE, Items.BLUE_DYE),
            new Pair<>(BROWN_LARGE_CANDLE, Items.BROWN_DYE),
            new Pair<>(CYAN_LARGE_CANDLE, Items.CYAN_DYE),
            new Pair<>(GRAY_LARGE_CANDLE, Items.GRAY_DYE),
            new Pair<>(GREEN_LARGE_CANDLE, Items.GREEN_DYE),
            new Pair<>(LIGHT_BLUE_LARGE_CANDLE, Items.LIGHT_BLUE_DYE),
            new Pair<>(LIGHT_GRAY_LARGE_CANDLE, Items.LIGHT_GRAY_DYE),
            new Pair<>(LIME_LARGE_CANDLE, Items.LIME_DYE),
            new Pair<>(MAGENTA_LARGE_CANDLE, Items.MAGENTA_DYE),
            new Pair<>(ORANGE_LARGE_CANDLE, Items.ORANGE_DYE),
            new Pair<>(PINK_LARGE_CANDLE, Items.PINK_DYE),
            new Pair<>(PURPLE_LARGE_CANDLE, Items.PURPLE_DYE),
            new Pair<>(RED_LARGE_CANDLE, Items.RED_DYE),
            new Pair<>(WHITE_LARGE_CANDLE, Items.WHITE_DYE),
            new Pair<>(YELLOW_LARGE_CANDLE, Items.YELLOW_DYE)
    };

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
