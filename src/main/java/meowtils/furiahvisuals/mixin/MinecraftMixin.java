package meowtils.furiahvisuals.mixin;

import meowtils.furiahvisuals.core.FuriahsVisuals;
import meowtils.furiahvisuals.hook.Install;
import meowtils.furiahvisuals.standalone.FuriahBootstrap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Substitui os eventos do Forge (ClientTick, KeyInput, GuiOpen) pelos pontos
 * equivalentes do ciclo do Minecraft.
 */
@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Inject(method = "runTick", at = @At("HEAD"))
    private void fv$bootstrap(CallbackInfo ci) {
        FuriahBootstrap.tick((Minecraft) (Object) this);
    }

    @Inject(method = "runTick", at = @At("TAIL"))
    private void fv$clientTick(CallbackInfo ci) {
        if (FuriahsVisuals.instance != null) {
            Install.tickEnd();
        }
    }

    @Inject(
        method = "runTick",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/input/Mouse;next()Z", shift = At.Shift.BEFORE)
    )
    private void fv$mouseInput(CallbackInfo ci) {
        Install.mouseInput();
    }

    @Inject(method = "dispatchKeypresses", at = @At("HEAD"))
    private void fv$keyInput(CallbackInfo ci) {
        if (FuriahsVisuals.instance != null) {
            Install.keyInput();
        }
    }

    @Inject(method = "displayGuiScreen", at = @At("HEAD"), cancellable = true)
    private void fv$guiOpen(GuiScreen gui, CallbackInfo ci) {
        if (FuriahsVisuals.instance != null && Install.guiOpen(gui)) {
            ci.cancel();
        }
    }
}