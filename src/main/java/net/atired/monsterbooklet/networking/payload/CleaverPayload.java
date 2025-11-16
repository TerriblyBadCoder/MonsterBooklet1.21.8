package net.atired.monsterbooklet.networking.payload;


import net.atired.monsterbooklet.networking.MonsterBookletConstants;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;

public record CleaverPayload(int playerID, double xVel, double yVel, double zVel) implements CustomPayload {
    public static final Id<CleaverPayload> ID = new Id<>(MonsterBookletConstants.HATCHET_PACKET_ID);
    public static final PacketCodec<RegistryByteBuf, CleaverPayload> CODEC = PacketCodec.tuple(PacketCodecs.INTEGER, CleaverPayload::playerID,PacketCodecs.DOUBLE, CleaverPayload::xVel,PacketCodecs.DOUBLE, CleaverPayload::yVel,PacketCodecs.DOUBLE, CleaverPayload::zVel, CleaverPayload::new);


    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
