package emberfx.mixin;

import emberfx.EmberFX;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityModel.class)
public class DanceMixin {
    @Inject(method = "setAngles(Lnet/minecraft/entity/LivingEntity;FFFFF)V", at = @At("TAIL"))
    private void emberfx$dance(LivingEntity entity, float limb, float distance, float age,
                               float yaw, float pitch, CallbackInfo ci) {
        if (EmberFX.dance == 0 || entity != MinecraftClient.getInstance().player) return;
        PlayerEntityModel<?> m = (PlayerEntityModel<?>) (Object) this;
        float s = MathHelper.sin(age * 0.4f);
        if (EmberFX.dance == 1) {          // волна
            m.rightArm.roll = 1.6f + s * 0.6f;
            m.leftArm.roll = -1.6f + s * 0.6f;
            m.head.roll = s * 0.2f;
        } else if (EmberFX.dance == 2) {   // диско
            m.rightArm.pitch = s > 0 ? -2.8f : -0.4f;
            m.rightArm.roll = s > 0 ? 0.5f : -0.4f;
            m.leftArm.roll = -0.6f;
            m.rightLeg.roll = Math.max(s, 0) * 0.3f;
            m.leftLeg.roll = Math.min(s, 0) * 0.3f;
        } else if (EmberFX.dance == 4) {   // билли баунс: пружинистые покачивания
            float side = MathHelper.sin(age * 0.45f);
            float beat = Math.abs(MathHelper.cos(age * 0.45f));
            m.rightArm.pitch = -1.0f - beat * 0.3f;
            m.leftArm.pitch = -1.0f - beat * 0.3f;
            m.rightArm.yaw = side * 0.7f;
            m.leftArm.yaw = side * 0.7f;
            m.rightLeg.roll = 0.1f + beat * 0.25f;
            m.leftLeg.roll = -0.1f - beat * 0.25f;
            m.head.roll = side * 0.2f;
        } else {                           // робот: движения рывками
            float step = Math.round(s * 2) / 2f;
            m.rightArm.pitch = -1.5f + step;
            m.leftArm.pitch = -1.5f - step;
            m.head.yaw = step * 0.6f;
        }
        m.hat.copyTransform(m.head);
        m.rightSleeve.copyTransform(m.rightArm);
        m.leftSleeve.copyTransform(m.leftArm);
        m.rightPants.copyTransform(m.rightLeg);
        m.leftPants.copyTransform(m.leftLeg);
    }
}
