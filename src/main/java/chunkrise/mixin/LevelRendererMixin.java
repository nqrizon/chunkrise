package chunkrise.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.util.Util;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Chunk Rise: new chunk sections rise from below the ground.
 * We shift the Y coordinate that is written into the per-section info
 * (the same place where vanilla writes the fade-in visibility).
 */
@Mixin(LevelRenderer.class)
public class LevelRendererMixin {

    // How long the animation lasts (milliseconds).
    private static final long DURATION_MS = 1200L;
    // How many blocks below the final position the chunk starts.
    private static final float DEPTH_BLOCKS = 48.0F;

    @ModifyExpressionValue(
        method = "extractSectionDrawGroups",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/core/BlockPos;getY()I"),
        require = 1
    )
    private int chunkrise$riseFromBelow(
        int originalY,
        @Local(ordinal = 0) SectionRenderDispatcher.RenderSection section
    ) {
        float progress = section.getVisibility(Util.getMillis(), DURATION_MS);
        if (progress >= 1.0F) {
            return originalY;
        }
        float inv = 1.0F - progress;
        float eased = 1.0F - inv * inv * inv; // ease-out cubic
        return originalY - Math.round((1.0F - eased) * DEPTH_BLOCKS);
    }
}
