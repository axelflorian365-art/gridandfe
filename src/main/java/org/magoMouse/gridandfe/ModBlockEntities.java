package org.magoMouse.gridandfe;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.magoMouse.gridandfe.BlockEntities.FeLampBlockEntity;

import java.util.function.Supplier;

public class ModBlockEntities
{

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(
                    BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    Gridandfe.MODID
            );

    public static final Supplier<BlockEntityType<FeLampBlockEntity>> FE_LAMP_BE =
            BLOCK_ENTITIES.register(
                    "fe_lamp_be",
                    () -> BlockEntityType.Builder.of(
                            FeLampBlockEntity::new,
                            Gridandfe.FE_LAMP.get()
                    ).build(null)
            );
}