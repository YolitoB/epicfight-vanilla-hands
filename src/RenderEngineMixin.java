package local.epicfightvanillahands.mixin;

import local.epicfightvanillahands.CombatPlayback;
import net.neoforged.neoforge.client.event.RenderHandEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.client.events.engine.RenderEngine;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;

@Mixin(value = RenderEngine.class, remap = false)
abstract class RenderEngineMixin {
    @Inject(method = "epicfight$renderHand", at = @At("HEAD"), cancellable = true)
    private void vanillaHands$keepVanillaHandsOutsideCombatActions(RenderHandEvent event, CallbackInfo callback) {
        if (!CombatPlayback.isVisible(EpicFightCapabilities.getCachedLocalPlayerPatch())) {
            callback.cancel();
        }
    }

    @Inject(method = "lambda$epicfight$computeCameraAngles$10", at = @At("HEAD"), cancellable = true)
    private void vanillaHands$keepVanillaCameraOutsideCombatActions(
        ViewportEvent.ComputeCameraAngles event, LocalPlayerPatch player, CallbackInfo callback
    ) {
        if (!CombatPlayback.isVisible(player)) {
            callback.cancel();
        }
    }
}
