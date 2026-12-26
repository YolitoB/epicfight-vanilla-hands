package local.epicfightvanillahands.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.LayerOffAnimation;
import yesman.epicfight.api.asset.AssetAccessor;

@Mixin(value = LayerOffAnimation.class, remap = false)
public interface LayerOffAccess {
    @Accessor("lastAnimation")
    AssetAccessor<? extends DynamicAnimation> vanillaHands$getSource();
}
