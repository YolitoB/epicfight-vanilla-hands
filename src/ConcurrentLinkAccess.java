package local.epicfightvanillahands.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import yesman.epicfight.api.animation.types.ConcurrentLinkAnimation;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.asset.AssetAccessor;

@Mixin(value = ConcurrentLinkAnimation.class, remap = false)
public interface ConcurrentLinkAccess {
    @Accessor("currentAnimation")
    AssetAccessor<? extends DynamicAnimation> vanillaHands$getSource();
}
