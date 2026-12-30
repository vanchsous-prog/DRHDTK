package emberfx.mixin;

import emberfx.EmberFX;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientWorld.class)
public class SkyMixin {
    @Inject(method = "getSkyColor", at = @At("HEAD"), cancellable = true)
    private void emberfx$sky(Vec3d pos, float delta, CallbackInfoReturnable<Vec3d> cir) {
        if (EmberFX.enabled) cir.setReturnValue(new Vec3d(0.55, 0.02, 0.0));
    }
}
