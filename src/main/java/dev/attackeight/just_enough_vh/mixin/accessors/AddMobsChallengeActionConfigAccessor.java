package dev.attackeight.just_enough_vh.mixin.accessors;

import iskallia.vault.core.vault.challenge.action.AddMobsChallengeAction;
import iskallia.vault.core.world.roll.IntRoll;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = AddMobsChallengeAction.Config.class, remap = false)
public interface AddMobsChallengeActionConfigAccessor {
    @Accessor
    IntRoll getCount();
}
