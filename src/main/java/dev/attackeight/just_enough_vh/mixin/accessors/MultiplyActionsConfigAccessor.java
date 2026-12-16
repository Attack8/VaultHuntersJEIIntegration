package dev.attackeight.just_enough_vh.mixin.accessors;

import iskallia.vault.core.vault.challenge.action.MultiplyActionsChallengeAction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = MultiplyActionsChallengeAction.Config.class, remap = false)
public interface MultiplyActionsConfigAccessor {
    @Accessor
    String getName();
}
