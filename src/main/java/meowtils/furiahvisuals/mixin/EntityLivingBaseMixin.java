package meowtils.furiahvisuals.mixin;

import meowtils.furiahvisuals.core.FuriahsVisuals;
import meowtils.furiahvisuals.hook.Install;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** LivingDeathEvent: mortes de outros jogadores vistas pelo cliente. */
@Mixin(EntityLivingBase.class)
public class EntityLivingBaseMixin {
    @Inject(method = "onDeath", at = @At("HEAD"))
    private void fv$onDeath(DamageSource source, CallbackInfo ci) {
        if (!((Object) this instanceof EntityPlayer)) {
            return;
        }
        EntityPlayer self = (EntityPlayer) (Object) this;
        if (FuriahsVisuals.instance != null && self.worldObj != null && self.worldObj.isRemote
            && self != Minecraft.getMinecraft().thePlayer) {
            Install.livingDeath(self);
        }
    }
}