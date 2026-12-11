package com.code.aseoha.core.tardis.protocol;

import com.code.aseoha.core.helpers.PlayerHelper;
import com.code.aseoha.core.tardis.upgrades.HostileEjection;
import net.minecraft.entity.CreatureEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.monster.MonsterEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.concurrent.TickDelayedTask;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fml.server.ServerLifecycleHooks;
import net.tardis.mod.constants.TardisConstants;
import net.tardis.mod.protocols.Protocol;
import net.tardis.mod.tileentities.ConsoleTile;
import net.tardis.mod.tileentities.exteriors.ExteriorTile;
import org.lwjgl.system.MemoryUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class EjectProtocol extends Protocol {
    @Override
    public void call(World world, PlayerEntity playerIn, ConsoleTile console) {
        LazyOptional<HostileEjection> upgrade = console.getUpgrade(HostileEjection.class);
        long ejectHostilesAddr = MemoryUtil.nmemAlloc(1); // I'd rather use a pointer than an AtomicBoolean, sorry Loqor.
        MemoryUtil.memPutByte(ejectHostilesAddr, (byte) 0);
        boolean ejectHostiles;

        try {
            MemoryUtil.memPutByte(ejectHostilesAddr, (byte) 0);

            upgrade.ifPresent(u ->
                    MemoryUtil.memPutByte(ejectHostilesAddr, (byte) (u.isActivated() ? 1 : 0))
            );

            ejectHostiles = MemoryUtil.memGetByte(ejectHostilesAddr) == 1;
        } finally {
            MemoryUtil.nmemFree(ejectHostilesAddr);
        }

        ExteriorTile ext = console.getExteriorType().getExteriorTile(console);
        if (ext == null) { return; }
        List<Entity> toTeleport = new ArrayList<>();
        ServerWorld sw = ServerLifecycleHooks.getCurrentServer().getLevel(world.dimension());
        if (sw == null) return;

        sw.getAllEntities().forEach(entity -> {
            if (entity instanceof LivingEntity) {
                if (entity instanceof PlayerEntity && !PlayerHelper.HasKey((PlayerEntity) entity, console)) {
                    toTeleport.add(entity);
                    return;
                }

                if (entity instanceof MonsterEntity) {
                    if (ejectHostiles)
                        toTeleport.add(entity);
                }

                else toTeleport.add(entity);
            }
        });

        console.getDoor().ifPresent(door -> door.teleportEntities(toTeleport));

        if (world.isClientSide) {
            playerIn.closeContainer();
        }
    }

    @Override
    public String getSubmenu() {
        return TardisConstants.Strings.SECURITY_MENU;
    }
}
