package dev.attackeight.just_enough_vh.mixin.accessors;

import iskallia.vault.config.greed.GreedRushConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

@Mixin(value = GreedRushConfig.GreedCrystalPillarEntry.class, remap = false)
public interface GreedPillarEntryAccessor {

    @Accessor
    String getItem();

    @Accessor
    List<String> getItems();

    @Accessor
    int getMinAmount();

    @Accessor
    int getMaxAmount();

    @Accessor
    Integer getWeight();
}
