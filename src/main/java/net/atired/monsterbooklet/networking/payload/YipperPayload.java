package net.atired.monsterbooklet.networking.payload;


import net.atired.monsterbooklet.networking.MonsterBookletConstants;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;

public record YipperPayload(int entityID, int playerID, double xVel, double yVel, double zVel) implements CustomPayload {
    public static final Id<YipperPayload> ID = new Id<>(MonsterBookletConstants.YIPPER_PACKET_ID);
    public static final PacketCodec<RegistryByteBuf, YipperPayload> CODEC = PacketCodec.tuple(PacketCodecs.INTEGER, YipperPayload::entityID,PacketCodecs.INTEGER,YipperPayload::playerID,PacketCodecs.DOUBLE,YipperPayload::xVel,PacketCodecs.DOUBLE,YipperPayload::yVel,PacketCodecs.DOUBLE,YipperPayload::zVel, YipperPayload::new);


    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
