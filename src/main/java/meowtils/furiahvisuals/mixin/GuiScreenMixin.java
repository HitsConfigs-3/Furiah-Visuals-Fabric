package meowtils.furiahvisuals.mixin;

import meowtils.furiahvisuals.core.FuriahsVisuals;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Registra o comando {@code /furiah} sem depender do ClientCommandHandler do Forge. */
@Mixin(GuiScreen.class)
public class GuiScreenMixin {
    @Inject(method = "sendChatMessage(Ljava/lang/String;Z)V", at = @At("HEAD"), cancellable = true)
    private void fv$command(String message, boolean addToChat, CallbackInfo ci) {
        if (FuriahsVisuals.instance != null && FuriahsVisuals.handleCommand(message)) {
            Minecraft mc = Minecraft.getMinecraft();
            if (addToChat && mc.ingameGUI != null) {
                mc.ingameGUI.getChatGUI().addToSentMessages(message);
            }
            ci.cancel();
        }
    }
}