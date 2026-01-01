package io.fabianbuthere.lumora.block.custom;

import io.fabianbuthere.lumora.block.ModBlocks;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

public class BurningCandleBlock extends CandleBlock {
    public static final IntegerProperty BURN_LEVEL = IntegerProperty.create("burn", 0, 3);

    private static final VoxelShape[] SHAPES = new VoxelShape[] {
            Block.box(6.0D, 0.0D, 6.0D, 10.0D, 2.0D, 10.0D), // burn level 0
            Block.box(6.0D, 0.0D, 6.0D, 10.0D, 4.0D, 10.0D), // burn level 1
            Block.box(6.0D, 0.0D, 6.0D, 10.0D, 6.0D, 10.0D), // burn level 2
            Block.box(6.0D, 0.0D, 6.0D, 10.0D, 8.0D, 10.0D)  // burn level 3
    };

    private static final List<Vec3>[] PARTICLE_OFFSETS;

    static {
        PARTICLE_OFFSETS = new List[]{
                List.of(new Vec3(0.5, 0.25, 0.5)), // burn level 0
                List.of(new Vec3(0.5, 0.4, 0.5)), // burn level 1
                List.of(new Vec3(0.5, 0.55, 0.5)), // burn level 2
                List.of(new Vec3(0.5, 0.6875, 0.5))  // burn level 3
        };
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        if (state.getValue(BURN_LEVEL) < 3) {
            return List.of();
        }
        return super.getDrops(state, params);
    }

    private static boolean isIgnitingItem(Item item) {
        return item == Items.FLINT_AND_STEEL || item == Items.FIRE_CHARGE;
    }

    @Override
    @MethodsReturnNonnullByDefault public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (player.getAbilities().mayBuild && player.getItemInHand(hand).isEmpty() && state.getValue(LIT)) {
            extinguish(player, state, level, pos);
            return InteractionResult.sidedSuccess(level.isClientSide);
        } else if (player.getAbilities().mayBuild && isIgnitingItem(player.getItemInHand(hand).getItem()) &&
                !state.getValue(LIT) && state.getValue(BURN_LEVEL) >= 0 && !state.getValue(WATERLOGGED)) {
            level.setBlock(pos, state.setValue(LIT, Boolean.TRUE), 3);
            return InteractionResult.sidedSuccess(level.isClientSide);
        } else {
            return InteractionResult.PASS;
        }
    }

    @Override
    @MethodsReturnNonnullByDefault protected Iterable<Vec3> getParticleOffsets(BlockState state) {
        return PARTICLE_OFFSETS[state.getValue(BURN_LEVEL)];
    }

    public static Properties properties() {
        return Block.Properties.copy(Blocks.CANDLE).lightLevel(state -> state.getValue(LIT) ? 12 : 0);
    }

    public BurningCandleBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(BURN_LEVEL, 3).setValue(CANDLES, 1).setValue(LIT, Boolean.TRUE));
    }

    public BurningCandleBlock() {
        this(properties());
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int burn = state.getValue(BURN_LEVEL);
        return SHAPES[burn];
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(BURN_LEVEL);
    }

    protected int getStageBurnTicks(BlockState state) {
        return 300;
    }

    @Override
    @MethodsReturnNonnullByDefault public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return state.setValue(CANDLES, Integer.valueOf(1)).setValue(LIT, Boolean.TRUE).setValue(BURN_LEVEL, Integer.valueOf(3));
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        super.onPlace(state, level, pos, oldState, isMoving);
        if (!level.isClientSide) {
            level.scheduleTick(pos, this, this.getStageBurnTicks(state));
        }
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.tick(state, level, pos, random);
        if (!state.getValue(LIT)) {
            return;
        }
        int burn = state.getValue(BURN_LEVEL);
        int next = burn - 1;
        if (next < 0) {
            level.removeBlock(pos, false);
            level.setBlock(pos, ModBlocks.WAX_PILE.get().defaultBlockState(), 3);
        } else {
            BlockState newState = state.setValue(BURN_LEVEL, Integer.valueOf(next)).setValue(LIT, Boolean.TRUE);
            // If this is a scented candle, clear its scent flag before scheduling the next burn tick
            if (newState.getBlock() instanceof io.fabianbuthere.lumora.block.custom.ScentedCandleBlock) {
                BlockState cleared = newState.setValue(io.fabianbuthere.lumora.block.custom.ScentedCandleBlock.SCENT_TICK, Boolean.FALSE);
                level.setBlock(pos, cleared, 3);
                level.scheduleTick(pos, this, this.getStageBurnTicks(cleared));
            } else {
                level.setBlock(pos, newState, 3);
                level.scheduleTick(pos, this, this.getStageBurnTicks(newState));
            }
        }k
    }

    @Override
    public boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return false;
    }
}
