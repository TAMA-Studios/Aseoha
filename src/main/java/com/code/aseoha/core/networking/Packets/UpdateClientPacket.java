package com.code.aseoha.core.networking.Packets;

import net.minecraft.network.PacketBuffer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.fml.network.NetworkEvent;
import net.tardis.mod.helper.TardisHelper;
import net.tardis.mod.helper.WorldHelper;
import net.tardis.mod.tileentities.ConsoleTile;
import net.tardis.mod.world.dimensions.TDimensions;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.function.Supplier;

public class UpdateClientPacket {

    public UpdateClientPacket() {
    }

    public static void encode(@NotNull UpdateClientPacket mes, @NotNull PacketBuffer buffer) {
    }

    @NotNull
    @Contract("_ -> new")
    public static UpdateClientPacket decode(@NotNull PacketBuffer buffer) {
        return new UpdateClientPacket();
    }

    public static void handle(UpdateClientPacket mes, @NotNull Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerWorld world = Objects.requireNonNull(ctx.get().getSender()).getLevel();
            if (!WorldHelper.areDimensionTypesSame(world, TDimensions.DimensionTypes.TARDIS_TYPE)) return;
            TileEntity te = world.getBlockEntity(TardisHelper.TARDIS_POS);
            if (te instanceof ConsoleTile) {
                ((ConsoleTile) te).updateClient();
            }
        });
        ctx.get().setPacketHandled(true);
    }
}