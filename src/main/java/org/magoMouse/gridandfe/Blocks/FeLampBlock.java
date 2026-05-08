package org.magoMouse.gridandfe.Blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.magoMouse.gridandfe.BlockEntities.FeLampBlockEntity;

public class FeLampBlock extends Block implements EntityBlock
{

    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    public FeLampBlock(Properties properties)
    {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(LIT, false));
    }
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        builder.add(LIT);
    }
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state)
    {

        return new  FeLampBlockEntity(pos,state);
    }


    @Override
    public RenderShape getRenderShape(BlockState state)
    {
        return RenderShape.MODEL;
    }
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level,
            BlockState state,
            BlockEntityType<T> type)
    {
        return level.isClientSide ? null : (lvl, pos, st, be) ->
                FeLampBlockEntity.tick(lvl, pos, st, (FeLampBlockEntity) be);
    }

}