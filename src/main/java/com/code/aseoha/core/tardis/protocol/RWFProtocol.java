package com.code.aseoha.core.tardis.protocol;

import com.code.aseoha.core.interfaces.IHelpWithConsole;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import net.tardis.mod.constants.TardisConstants;
import net.tardis.mod.protocols.Protocol;
import net.tardis.mod.tileentities.ConsoleTile;

public class RWFProtocol extends Protocol {
    @Override
    public void call(World world, PlayerEntity playerIn, ConsoleTile console) {
        if (world.isClientSide)
            playerIn.closeContainer();
        console.setPilot(playerIn);
        ((IHelpWithConsole) console).Aseoha$SetRealWorldFlight(true);
    }

    @Override
    public String getSubmenu() {
        return TardisConstants.Strings.SECURITY_MENU;
    }
}
