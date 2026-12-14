package meowtils.furiahvisuals.mixin;

import meowtils.furiahvisuals.hook.Install;
import net.minecraft.client.renderer.RenderGlobal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Fallback da secao "sky" quando o profiler nao foi trocado. */
@Mixin(RenderGlobal.class)
public class RenderGlobalMixin {
    @Inject(method = "renderSky(FI)V", at = @At("HEAD"))
    private void fv$skyStart(float partialTicks, int pass, CallbackInfo ci) {
        Install.skyStart();
    }

    @Inject(method = "renderSky(FI)V", at = @At("RETURN"))
    private void fv$skyEnd(float partialTicks, int pass, CallbackInfo ci) {
        Install.skyEnd();
    }
}