package org.magoMouse.gridandfe.BlockEntities;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.energy.EnergyStorage;
import org.magoMouse.gridandfe.Blocks.FeLampBlock;
import org.magoMouse.gridandfe.ModBlockEntities;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.energy.IEnergyStorage;


public class FeLampBlockEntity extends BlockEntity
{
    private final EnergyStorage energy = new EnergyStorage(75);

    public IEnergyStorage getEnergy()
    {
        return energy;
    }
    public static void tick(Level level, BlockPos pos, BlockState state, FeLampBlockEntity be)
    {
        if (level.isClientSide) return;

        // simulación simple de consumo
        if (be.energy.getEnergyStored() > 0)
        {
            be.energy.extractEnergy(10, false);

            level.setBlock(pos,
                    state.setValue(FeLampBlock.LIT, true),
                    3
            );
        }
        else
        {
            level.setBlock(pos,
                    state.setValue(FeLampBlock.LIT, false),
                    3
            );
        }
    }


    public FeLampBlockEntity(BlockPos pos, BlockState state)
    {
        super(ModBlockEntities.FE_LAMP_BE.get(), pos, state);
    }


    public void addEnergy(int amount)
    {
        energy.receiveEnergy(amount, false);
    }

}