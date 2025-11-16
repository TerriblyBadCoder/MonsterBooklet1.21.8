package net.atired.monsterbooklet.networking.payload;


import net.atired.monsterbooklet.networking.MonsterBookletConstants;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;

public record VelSyncPayload( int playerID, double xVel, double yVel, double zVel) implements CustomPayload {
    public static final Id<VelSyncPayload> ID = new Id<>(MonsterBookletConstants.VELSYNC_PACKET_ID);
    public static final PacketCodec<RegistryByteBuf, VelSyncPayload> CODEC = PacketCodec.tuple(PacketCodecs.INTEGER, VelSyncPayload::playerID,PacketCodecs.DOUBLE, VelSyncPayload::xVel,PacketCodecs.DOUBLE, VelSyncPayload::yVel,PacketCodecs.DOUBLE, VelSyncPayload::zVel, VelSyncPayload::new);


    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
