package org.magoMouse.gridandfe;

import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

public class ModCapabilities
{
    public static void register(RegisterCapabilitiesEvent event)
    {
        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                ModBlockEntities.FE_LAMP_BE.get(),
                (be, direction) -> be.getEnergy()
        );
    }
}