package meowtils.furiahvisuals.mixin;

import meowtils.furiahvisuals.core.FuriahsVisuals;
import meowtils.furiahvisuals.hook.Bridge;
import meowtils.furiahvisuals.hook.Install;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.server.S02PacketChat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** ClientChatReceivedEvent: entrega a mensagem (e o tipo) para o mod. */
@Mixin(NetHandlerPlayClient.class)
public class NetHandlerPlayClientMixin {
    @Inject(method = "handleChat", at = @At("HEAD"))
    private void fv$chat(S02PacketChat packet, CallbackInfo ci) {
        if (FuriahsVisuals.instance != null && Bridge.active() && packet != null) {
            Install.chat(packet.getChatComponent(), packet.getType());
        }
    }
}