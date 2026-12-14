package meowtils.furiahvisuals.mixin;

import meowtils.furiahvisuals.hook.Install;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.RenderGlobal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Fallbacks de frame para quando o {@code Profiler} nao pode ser trocado
 * (por exemplo por outro mod de performance do OneClient).
 *
 * <p>Com o profiler trocado, {@code FvProfiler}/{@code Sections} ja chamam tudo
 * isto; os metodos de {@link Install} ignoram a chamada nesse caso.</p>
 */
@Mixin(EntityRenderer.class)
public class EntityRendererMixin {
    @Inject(method = "updateCameraAndRender", at = @At("HEAD"))
    private void fv$frameStart(float partialTicks, long nanoTime, CallbackInfo ci) {
        Install.renderTickStart(partialTicks);
    }

    @Inject(method = "updateCameraAndRender", at = @At("RETURN"))
    private void fv$frameEnd(float partialTicks, long nanoTime, CallbackInfo ci) {
        Install.renderTickEnd();
    }

    @Inject(method = "renderWorld", at = @At("HEAD"))
    private void fv$worldStart(float partialTicks, long finishTimeNano, CallbackInfo ci) {
        Install.worldStart(partialTicks);
    }

    @Inject(method = "renderWorld", at = @At("RETURN"))
    private void fv$worldEnd(float partialTicks, long finishTimeNano, CallbackInfo ci) {
        Install.worldEnd();
    }

    @Inject(
        method = "renderWorldPass",
        at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/EntityRenderer;renderHand:Z", shift = At.Shift.BEFORE)
    )
    private void fv$worldLast(int pass, float partialTicks, long finishTimeNano, CallbackInfo ci) {
        Install.renderWorldLast(partialTicks);
    }

    @Inject(method = "updateFogColor", at = @At("RETURN"))
    private void fv$fogColors(float partialTicks, CallbackInfo ci) {
        Install.fogColors();
    }

    @Inject(method = "updateLightmap", at = @At("RETURN"))
    private void fv$lightmapDone(float partialTicks, CallbackInfo ci) {
        Install.lightmapDone();
    }

    @Inject(method = "renderCloudsCheck", at = @At("HEAD"))
    private void fv$cloudsStart(RenderGlobal renderGlobal, float partialTicks, int pass, CallbackInfo ci) {
        Install.cloudsStart();
    }

    @Inject(method = "renderCloudsCheck", at = @At("RETURN"))
    private void fv$cloudsEnd(RenderGlobal renderGlobal, float partialTicks, int pass, CallbackInfo ci) {
        Install.cloudsEnd();
    }

    @Inject(method = "renderHand", at = @At("HEAD"))
    private void fv$renderHand(float partialTicks, int renderPass, CallbackInfo ci) {
        Install.renderHand(partialTicks, renderPass);
    }

    @Inject(method = "updateRenderer", at = @At("HEAD"))
    private void fv$worldTickStart(CallbackInfo ci) {
        Install.worldTickStart();
    }

    @Inject(method = "updateRenderer", at = @At("RETURN"))
    private void fv$worldTickEnd(CallbackInfo ci) {
        Install.worldTickEnd();
    }
}