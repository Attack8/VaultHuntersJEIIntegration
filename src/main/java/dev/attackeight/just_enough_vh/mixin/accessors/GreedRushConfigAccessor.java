package dev.attackeight.just_enough_vh.mixin.accessors;

import iskallia.vault.config.greed.GreedRushConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;
import java.util.Map;

@Mixin(value = GreedRushConfig.class, remap = false)
public interface GreedRushConfigAccessor {

    @Accessor
    Map<String, List<GreedRushConfig.GreedCrystalPillarEntry>> getGreedCrystalPillars();
}
