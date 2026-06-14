package dev.akshaj.morelightsources.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.AABB;

public class ListeningLampBlock extends Block {
    public static final MapCodec<ListeningLampBlock> CODEC = simpleCodec(ListeningLampBlock::new);
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final BooleanProperty LIT = BlockStateProperties.LIT;

    @Override
    public MapCodec<ListeningLampBlock> codec() {
        return CODEC;
    }

    public ListeningLampBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(POWERED, false).setValue(LIT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POWERED, LIT);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (!level.isClientSide() && !state.is(oldState.getBlock())) {
            level.scheduleTick(pos, this, 5);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        AABB lightBox = new AABB(pos).inflate(15.0);
        AABB powerBox = new AABB(pos).inflate(5.0);

        boolean shouldBeLit = !level.getEntitiesOfClass(Player.class, lightBox, EntitySelector.NO_SPECTATORS).isEmpty();
        boolean shouldBePowered = !level.getEntitiesOfClass(Player.class, powerBox, EntitySelector.NO_SPECTATORS).isEmpty();

        boolean currentlyLit = state.getValue(LIT);
        boolean currentlyPowered = state.getValue(POWERED);

        BlockState newState = state;

        if (currentlyLit != shouldBeLit) {
            newState = newState.setValue(LIT, shouldBeLit);
        }

        if (currentlyPowered != shouldBePowered) {
            newState = newState.setValue(POWERED, shouldBePowered);
        }

        if (newState != state) {
            level.setBlock(pos, newState, 3);

            if (currentlyPowered != shouldBePowered) {
                level.updateNeighborsAt(pos, this);
                level.updateNeighborsAt(pos.below(), this);
            }
        }

        level.scheduleTick(pos, this, 5);
    }

    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return state.getValue(POWERED) ? 15 : 0;
    }

    @Override
    protected int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return state.getValue(POWERED) ? 15 : 0;
    }
}