package com.code.aseoha.client.screens;

import com.code.aseoha.core.minecraft.entities.K9Entity;
import net.minecraft.client.Minecraft;
import net.tardis.mod.client.guis.monitors.IMonitorGui;

public class ScreenClientStuff {
    public static void OpenTARDISScreen(K9Entity k9, IMonitorGui k9mon) {
        Minecraft.getInstance().setScreen(new TARDISSubMenu(k9mon, k9));
    }

    public static void OpenK9Screen(K9Entity K9) {Minecraft.getInstance().setScreen(new K9Screen(K9) {});}
}