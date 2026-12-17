package cardejibka.quickexp.packets;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record OptOutPacket() implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<OptOutPacket> ID =
            new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("quickexp", "optout"));

    // StreamCodec.unit гарантирует, что пакет не читает и не пишет лишних байт
    public static final StreamCodec<RegistryFriendlyByteBuf, OptOutPacket> CODEC =
            StreamCodec.unit(new OptOutPacket());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}