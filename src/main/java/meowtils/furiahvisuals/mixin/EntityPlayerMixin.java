package meowtils.furiahvisuals.mixin;

import meowtils.furiahvisuals.core.FuriahsVisuals;
import meowtils.furiahvisuals.hook.Install;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** AttackEntityEvent. */
@Mixin(EntityPlayer.class)
public class EntityPlayerMixin {
    @Inject(method = "attackTargetEntityWithCurrentItem", at = @At("HEAD"))
    private void fv$attack(Entity target, CallbackInfo ci) {
        EntityPlayer self = (EntityPlayer) (Object) this;
        if (FuriahsVisuals.instance != null && self.worldObj != null && self.worldObj.isRemote
            && self == Minecraft.getMinecraft().thePlayer) {
            Install.attack(self, target);
        }
    }
}