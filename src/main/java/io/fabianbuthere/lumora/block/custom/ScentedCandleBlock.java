package io.fabianbuthere.lumora.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class ScentedCandleBlock extends BurningCandleBlock {
    public static final BooleanProperty SCENT_TICK = BooleanProperty.create("scent_tick");
    private final MobEffect effect;

    public ScentedCandleBlock(MobEffect effect, Properties properties) {
        super(properties);
        this.effect = effect;
        // ensure default state contains the scent flag
        this.registerDefaultState(this.defaultBlockState().setValue(SCENT_TICK, Boolean.FALSE));
    }

    public ScentedCandleBlock(MobEffect effect) {
        this(effect, properties());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<net.minecraft.world.level.block.Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(SCENT_TICK);
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        // If this is a scent-only tick, apply effect and clear the flag without invoking burn logic
        if (state.hasProperty(SCENT_TICK) && state.getValue(SCENT_TICK)) {
            if (state.getValue(LIT) && state.getValue(BURN_LEVEL) > 0) {
                var entities = level.getEntitiesOfClass(LivingEntity.class,
                        state.getShape(level, pos).bounds().inflate(8).move(pos));
                for (var entity : entities) {
                    entity.addEffect(new MobEffectInstance(effect, 100, 0,
                            false, false, true));
                }
                // keep the scent flag set and reschedule the scent-only tick
                level.scheduleTick(pos, this, 1);
                return;
            } else {
                return;
            }
        }

        super.tick(state, level, pos, random);

        BlockState newState = level.getBlockState(pos);
        if (newState.getBlock() == this && newState.getValue(LIT) && newState.getValue(BURN_LEVEL) > 0) {
            BlockState flagged = newState.setValue(SCENT_TICK, Boolean.TRUE);
            level.setBlock(pos, flagged, 3);
            level.scheduleTick(pos, this, 1);
        }
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        super.onPlace(state, level, pos, oldState, isMoving);
        if (!level.isClientSide && state.getValue(LIT) && state.getValue(BURN_LEVEL) > 0) {
            BlockState flagged = state.setValue(SCENT_TICK, Boolean.TRUE);
            level.setBlock(pos, flagged, 3);
            level.scheduleTick(pos, this, 1);
        }
    }

    public static Properties properties() {
        return BurningCandleBlock.properties();
    }
}
