package dev.attackeight.just_enough_vh.jei;

import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.woldsvaults.configs.Configs;
import xyz.iwolfking.woldsvaults.configs.vault.AbstractStatueLootConfig;
import xyz.iwolfking.woldsvaults.init.ModBlocks;

import java.util.ArrayList;
import java.util.List;

import static dev.attackeight.just_enough_vh.jei.JEIRecipeProvider.formatItemStack;
import static dev.attackeight.just_enough_vh.jei.TheVaultJEIPlugin.*;

public class VaultAdditionsJEIPlugin {

	public static void registerStatueCatalysts(IRecipeCatalystRegistration registration) {
		registration.addRecipeCatalyst(new ItemStack(ModBlocks.LOOT_STATUE_ARENA), VA_ARENA_STATUE);
		registration.addRecipeCatalyst(new ItemStack(ModBlocks.LOOT_STATUE_GIFT), VA_GIFT_STATUE);
		registration.addRecipeCatalyst(new ItemStack(ModBlocks.LOOT_STATUE_GIFT_MEGA), VA_MEGA_GIFT_STATUE);
		registration.addRecipeCatalyst(new ItemStack(ModBlocks.LOOT_STATUE_VAULT), VA_VAULT_STATUE);
		registration.addRecipeCatalyst(new ItemStack(iskallia.vault.init.ModBlocks.LOOT_STATUE), VA_OMEGA_STATUE);
	}

	public static void registerStatueRecipes(IRecipeRegistration registration) {
		registration.addRecipes(VA_ARENA_STATUE, getStatueLoot(Configs.STATUE_LOOT_ARENA));
		registration.addRecipes(VA_GIFT_STATUE, getStatueLoot(Configs.STATUE_LOOT_GIFT));
		registration.addRecipes(VA_MEGA_GIFT_STATUE, getStatueLoot(Configs.STATUE_LOOT_MEGA_GIFT));
		registration.addRecipes(VA_VAULT_STATUE, getStatueLoot(Configs.STATUE_LOOT_VAULT));
		registration.addRecipes(VA_OMEGA_STATUE, getStatueLoot(Configs.STATUE_LOOT_OMEGA));
	}

	public static void registerStatueCategories(IRecipeCategoryRegistration registration, IGuiHelper guiHelper) {
		registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, VA_ARENA_STATUE, ModBlocks.LOOT_STATUE_ARENA));
		registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, VA_GIFT_STATUE, ModBlocks.LOOT_STATUE_GIFT));
		registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, VA_MEGA_GIFT_STATUE, ModBlocks.LOOT_STATUE_GIFT_MEGA));
		registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, VA_VAULT_STATUE, ModBlocks.LOOT_STATUE_VAULT));
		registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, VA_OMEGA_STATUE, iskallia.vault.init.ModBlocks.LOOT_STATUE));
	}

	public static <T extends AbstractStatueLootConfig> List<LabeledLootInfo> getStatueLoot(T lootConfig) {
		List<LabeledLootInfo> toReturn = new ArrayList<>();
		List<ItemStack> items = new ArrayList<>();
		int interval = lootConfig.getInterval();
		int minCount = lootConfig.getRollRange().getMin();
		int maxCount = lootConfig.getRollRange().getMax();
		int totalWeight = lootConfig.getDrops().getTotalWeight();
		lootConfig.getDrops().forEach((product, weight) ->
				items.add(formatItemStack(product.generateItemStack(), product.amountMin, product.amountMax, weight.intValue(), totalWeight, null)));
		toReturn.add(LabeledLootInfo.of(items,
				new TextComponent("Interval: " + interval),
				new TextComponent("Count: " + minCount + " - " + maxCount)
		));
		return toReturn;
	}
}
