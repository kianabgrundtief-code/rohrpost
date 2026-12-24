package de.rohrpost;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.Vec3;

public class TubeBlock extends Block {
    public static final EnumProperty<Direction> FACING = BlockStateProperties.FACING;
    private final double speed;

    public TubeBlock(Properties properties, double speed) {
        super(properties);
        this.speed = speed;
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    // Luft stroemt dahin, wohin du beim Platzieren schaust
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getNearestLookingDirection());
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity,
                                InsideBlockEffectApplier effects, boolean precise) {
        Direction dir = state.getValue(FACING);
        // Zur Rohrmitte ziehen, damit man in Kurven nicht rausfliegt
        double x = (pos.getX() + 0.5 - entity.getX()) * 0.3;
        double y = (pos.getY() + 0.2 - entity.getY()) * 0.3;
        double z = (pos.getZ() + 0.5 - entity.getZ()) * 0.3;
        if (dir.getStepX() != 0) x = dir.getStepX() * speed;
        if (dir.getStepY() != 0) y = dir.getStepY() * speed;
        if (dir.getStepZ() != 0) z = dir.getStepZ() * speed;
        entity.setDeltaMovement(new Vec3(x, y, z));
        entity.resetFallDistance();
    }
}
