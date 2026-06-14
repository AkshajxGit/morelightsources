package dev.akshaj.morelightsources.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

public class BrazierBlock extends Block {
    public static final BooleanProperty LIT = BlockStateProperties.LIT;

    public BrazierBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(LIT, true));
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(LIT)) {
            double x = (double) pos.getX() + 0.5;
            double z = (double) pos.getZ() + 0.5;
            double y = (double) pos.getY() + 0.4 + (random.nextDouble() * 0.4);
            double xOffset = (random.nextDouble() * 0.6) - 0.3;
            double zOffset = (random.nextDouble() * 0.6) - 0.3;
            if (random.nextInt(5) == 0) {
                level.addParticle(ParticleTypes.LAVA, x + xOffset, y, z + zOffset, 0.0, 0.0, 0.0);
            }
            if (random.nextInt(3) == 0) {
                level.addParticle(ParticleTypes.SMOKE, x + xOffset, y, z + zOffset, 0.0, 0.0, 0.0);
            }
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            level.setBlock(pos, state.setValue(LIT, !state.getValue(LIT)), 3);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LIT);
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
        if (state.getValue(LIT) && !entity.fireImmune() && entity instanceof LivingEntity) {
            entity.hurt(level.damageSources().campfire(), 1.0f);
        }
        super.stepOn(level, pos, state, entity);
    }
}