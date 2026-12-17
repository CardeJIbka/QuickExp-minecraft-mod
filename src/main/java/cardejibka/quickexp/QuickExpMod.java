package cardejibka.quickexp;

import cardejibka.quickexp.packets.OptOutPacket;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class QuickExpMod implements ModInitializer {
    public static final String MOD_ID = "quickexp";

    @Override
    public void onInitialize() {
        // Регистрируем пакет в общем инициализаторе (работает и для клиента, и для сервера)
        PayloadTypeRegistry.serverboundPlay().register(OptOutPacket.ID, OptOutPacket.CODEC);

        // Обязательный обработчик на стороне сервера, иначе будет Network Protocol Error
        ServerPlayNetworking.registerGlobalReceiver(OptOutPacket.ID, (payload, context) -> {
            context.server().execute(() -> {
                // Игрок context.player() сообщил, что у него стоит клиентский мод (opt-out)
            });
        });
    }
}
