package com.code.aseoha.core.interfaces;

import com.code.aseoha.core.misc.Pilot;
import net.minecraft.entity.player.PlayerEntity;

public interface IHelpWithPlayerEntity {
    void Aseoha$SetPilot(Pilot pilot);

    Pilot Aseoha$GetPilot();

    Pilot Aseoha$CreatePilot(PlayerEntity player);
}
