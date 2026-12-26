package local.epicfightvanillahands;

import local.epicfightvanillahands.mixin.ConcurrentLinkAccess;
import local.epicfightvanillahands.mixin.LayerOffAccess;
import net.minecraft.resources.ResourceLocation;
import yesman.epicfight.api.animation.LivingMotion;
import yesman.epicfight.api.animation.LivingMotions;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.ConcurrentLinkAnimation;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.GuardAnimation;
import yesman.epicfight.api.animation.types.LayerOffAnimation;
import yesman.epicfight.api.animation.types.LinkAnimation;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.client.animation.ClientAnimator;
import yesman.epicfight.api.client.animation.Layer;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;

public final class CombatPlayback {
    private CombatPlayback() {
    }

    public static boolean isVisible(LocalPlayerPatch player) {
        if (player == null || !player.isEpicFightMode()) {
            return false;
        }

        ClientAnimator animator = player.getClientAnimator();
        // Epic Fight resolves held weapon guard and shield use to distinct motions.
        LivingMotion motion = animator.currentCompositeMotion();
        if (motion == LivingMotions.BLOCK || motion == LivingMotions.BLOCK_SHIELD) {
            return true;
        }

        Layer.BaseLayer base = animator.baseLayer;
        if (isCombatLayer(base)) {
            return true;
        }
        for (Layer.Priority priority : base.getBaseLayerPriority().highers()) {
            if (isCombatLayer(base.getLayer(priority))) {
                return true;
            }
        }
        return false;
    }

    private static boolean isCombatLayer(Layer layer) {
        if (layer == null || layer.isOff()) {
            return false;
        }

        DynamicAnimation playing = layer.animationPlayer.getAnimation().get();
        // Use playback instead of the hit window, which ends before recovery.
        if (playing instanceof LinkAnimation link) {
            return isCombatClip(link.getRealAnimation()) || isCombatClip(link.getFromAnimation());
        }
        if (playing instanceof ConcurrentLinkAnimation link) {
            return isCombatClip(link.getRealAnimation())
                || isCombatClip(((ConcurrentLinkAccess) link).vanillaHands$getSource());
        }
        if (playing instanceof LayerOffAnimation fade) {
            return isCombatClip(((LayerOffAccess) fade).vanillaHands$getSource());
        }
        return isCombatAnimation(playing);
    }

    private static boolean isCombatClip(AssetAccessor<? extends DynamicAnimation> animation) {
        if (animation == null) {
            return false;
        }
        DynamicAnimation value = animation.get();
        if (isCombatAnimation(value)) {
            return true;
        }
        AssetAccessor<? extends DynamicAnimation> real = value == null ? null : value.getRealAnimation();
        return real != null && real != animation && isCombatAnimation(real.get());
    }

    private static boolean isCombatAnimation(DynamicAnimation animation) {
        if (animation instanceof AttackAnimation || animation instanceof GuardAnimation) {
            return true;
        }
        if (!(animation instanceof StaticAnimation clip)) {
            return false;
        }

        // EFIS registers separate clips for preparation, release, and channeling.
        ResourceLocation id = clip.getRegistryName();
        if (id == null || !id.getNamespace().equals("efiscompat")) {
            return false;
        }
        String path = id.getPath();
        return path.startsWith("biped/living/chanting_")
            || path.startsWith("biped/living/casting_")
            || path.startsWith("biped/living/continuous_");
    }
}
