package emberfx.mixin;

import emberfx.EmberFX;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

@Mixin(HeldItemRenderer.class)
public class HandMixin {
    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"))
    private void emberfx$before(AbstractClientPlayerEntity player, float tickDelta, float pitch, Hand hand,
            float swing, ItemStack item, float equip, MatrixStack matrices,
            VertexConsumerProvider consumers, int light, CallbackInfo ci) {
        matrices.push();
        Arm arm = hand == Hand.MAIN_HAND ? player.getMainArm() : player.getMainArm().getOpposite();
        float side = arm == Arm.RIGHT ? 1 : -1;
        if (EmberFX.hand == 1) matrices.translate(0, 0, -0.25);
        if (EmberFX.hand == 2) matrices.translate(0, -0.15, 0);
        if (swing > 0 && EmberFX.swing != 0) {
            matrices.translate(side * 0.56, -0.52, -0.72);
            if (EmberFX.swing == 1)
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side * swing * 360));
            else
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-60 * MathHelper.sin(swing * MathHelper.PI)));
            matrices.translate(-side * 0.56, 0.52, 0.72);
        }
    }

    @Inject(method = "renderFirstPersonItem", at = @At("RETURN"))
    private void emberfx$after(AbstractClientPlayerEntity player, float tickDelta, float pitch, Hand hand,
            float swing, ItemStack item, float equip, MatrixStack matrices,
            VertexConsumerProvider consumers, int light, CallbackInfo ci) {
        matrices.pop();
    }
}
