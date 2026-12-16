package dev.attackeight.just_enough_vh.jei;

import dev.attackeight.just_enough_vh.JustEnoughVH;
import dev.attackeight.just_enough_vh.jei.category.*;
import static dev.attackeight.just_enough_vh.jei.JEIRecipeProvider.*;

import dev.attackeight.just_enough_vh.JustEnoughVH.ModConfig;
import iskallia.vault.core.world.loot.LootSources;
import iskallia.vault.init.ModBlocks;
import iskallia.vault.init.ModConfigs;
import iskallia.vault.init.ModItems;
import iskallia.vault.integration.jei.lootinfo.LootInfo;
import iskallia.vault.integration.jei.lootinfo.LootInfoRecipeCategory;
import iskallia.vault.item.data.InscriptionData;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import static mezz.jei.api.recipe.RecipeIngredientRole.*;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.ArrayList;
import java.util.List;

@JeiPlugin
@SuppressWarnings("unused")
@ParametersAreNonnullByDefault
public class TheVaultJEIPlugin implements IModPlugin {

    public static final RecipeType<ForgeItem> CATALYSTS = RecipeType.create(JustEnoughVH.ID, "forge_catalysts", ForgeItem.class);
    public static final RecipeType<ForgeItem> TOOLS = RecipeType.create(JustEnoughVH.ID, "forge_tools", ForgeItem.class);
    public static final RecipeType<ForgeItem> GEAR = RecipeType.create(JustEnoughVH.ID, "forge_gear", ForgeItem.class);
    public static final RecipeType<ForgeItem> TRINKETS = RecipeType.create(JustEnoughVH.ID, "trinket", ForgeItem.class);
    public static final RecipeType<ForgeItem> INSCRIPTIONS = RecipeType.create(JustEnoughVH.ID, "forge_inscription", ForgeItem.class);
    public static final RecipeType<ForgeItem> JEWEL_CRAFTING = RecipeType.create(JustEnoughVH.ID, "jewel_crafting", ForgeItem.class);
    public static final RecipeType<ForgeItem> AUGMENT_STATION = RecipeType.create(JustEnoughVH.ID, "augment_station", ForgeItem.class);
    public static final RecipeType<ForgeItem> COMPANION_RELIC = RecipeType.create(JustEnoughVH.ID, "companion_relic_crafting", ForgeItem.class);
    public static final RecipeType<ForgeItem> COMPANION_TRAIL = RecipeType.create(JustEnoughVH.ID, "companion_trail_crafting", ForgeItem.class);

    public static final RecipeType<RecyclerRecipe> VAULT_RECYCLER = RecipeType.create(JustEnoughVH.ID, "vault_recycler", RecyclerRecipe.class);

    public static final RecipeType<LootInfo> MYSTERY_EGG = RecipeType.create(JustEnoughVH.ID, "mystery_egg", LootInfo.class);
    public static final RecipeType<LootInfo> HOSTILE_EGG = RecipeType.create(JustEnoughVH.ID, "hostile_egg", LootInfo.class);
    public static final RecipeType<LootInfo> VAULT_HOSTILE_EGG = RecipeType.create(JustEnoughVH.ID, "vault_hostile_egg", LootInfo.class);

    public static final RecipeType<LabeledLootInfo> BLACK_MARKET = RecipeType.create(JustEnoughVH.ID, "black_market", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> MOD_BOX = RecipeType.create(JustEnoughVH.ID, "mod_box", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> BOUNTY_REWARDS = RecipeType.create(JustEnoughVH.ID, "bounty_rewards", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> SHOP_PEDESTAL = RecipeType.create(JustEnoughVH.ID, "shop_pedestal", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> ALTAR_INGREDIENTS = RecipeType.create(JustEnoughVH.ID, "altar_ingredients", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> EXOTIC_ALTAR_INGREDIENTS = RecipeType.create(JustEnoughVH.ID, "exotic_altar_ingredients", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> GREED_INGREDIENTS = RecipeType.create(JustEnoughVH.ID, "greed_ingredients", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> BRAZIER_PILLAGE = RecipeType.create(JustEnoughVH.ID, "brazier_pillage", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> CHALLENGE_ACTION_LOOT = RecipeType.create(JustEnoughVH.ID, "challenge_action_loot", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> CHAMPION_LOOT = RecipeType.create(JustEnoughVH.ID, "champion_loot", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> DRAGON_GOBLINS = RecipeType.create(JustEnoughVH.ID, "dragon_goblins", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> ROYALE_LOOT = RecipeType.create(JustEnoughVH.ID, "royale_loot", LabeledLootInfo.class);

    // Optional
    public static final RecipeType<LabeledLootInfo> MATERIAL_BOX = RecipeType.create(JustEnoughVH.ID, "material_box", LabeledLootInfo.class);

    // Vault Additions
    public static final RecipeType<LabeledLootInfo> VA_ARENA_STATUE = RecipeType.create(JustEnoughVH.ID, "va_arena_statue", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> VA_GIFT_STATUE = RecipeType.create(JustEnoughVH.ID, "va_gift_statue", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> VA_MEGA_GIFT_STATUE = RecipeType.create(JustEnoughVH.ID, "va_mega_gift_statue", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> VA_VAULT_STATUE = RecipeType.create(JustEnoughVH.ID, "va_vault_statue", LabeledLootInfo.class);

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.CATALYST_INFUSION_TABLE), CATALYSTS);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.TOOL_STATION), TOOLS);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.VAULT_FORGE), GEAR);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.TRINKET_FORGE), TRINKETS);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.INSCRIPTION_TABLE), INSCRIPTIONS);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.JEWEL_CRAFTING_TABLE), JEWEL_CRAFTING);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.AUGMENT_STATION), AUGMENT_STATION);
        registration.addRecipeCatalyst(new ItemStack(ModItems.MYSTERY_EGG), MYSTERY_EGG);
        registration.addRecipeCatalyst(new ItemStack(ModItems.MYSTERY_HOSTILE_EGG), HOSTILE_EGG);
        registration.addRecipeCatalyst(new ItemStack(ModItems.VAULT_HOSTILE_EGG), VAULT_HOSTILE_EGG);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.BLACK_MARKET), BLACK_MARKET);
        registration.addRecipeCatalyst(new ItemStack(ModItems.MOD_BOX), MOD_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.BOUNTY_BLOCK), BOUNTY_REWARDS);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.SHOP_PEDESTAL), SHOP_PEDESTAL);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.GOLD_COIN_PILE), SHOP_PEDESTAL);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.VAULT_ALTAR), ALTAR_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.VAULT_ROCK), ALTAR_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.PLUNDERER_PEARL), ALTAR_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.WARDENS_PEARL), ALTAR_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.CRYSTAL_SEAL_CAKE), ALTAR_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.CRYSTAL_SEAL_RAID), ALTAR_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.CRYSTAL_SEAL_HERALD), ALTAR_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.CRYSTAL_SEAL_TIME_TRIAL), ALTAR_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.CRYSTAL_SEAL_VAULT_ROYALE), ALTAR_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.CRYSTAL_SEAL_VAULT_ROYALE_PVP), ALTAR_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.CRYSTAL_SEAL_PVP), ALTAR_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.VAULT_ALTAR), EXOTIC_ALTAR_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.EXOTIC_VAULT_ROCK), EXOTIC_ALTAR_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.VAULT_ALTAR), GREED_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModItems.VAULT_CRYSTAL), GREED_INGREDIENTS);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.VAULT_RECYCLER), VAULT_RECYCLER);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.RAID_CONTROLLER), CHALLENGE_ACTION_LOOT);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.ELITE_CONTROLLER), CHALLENGE_ACTION_LOOT);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.X_MARK_CONTROLLER), CHALLENGE_ACTION_LOOT);
        registration.addRecipeCatalyst(new ItemStack(ModItems.INSCRIPTION), DRAGON_GOBLINS);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.ROYALE_CRATE), ROYALE_LOOT);

        LootSources.sources().forEach(source -> {
            ItemStack icon = source.id().getPath().equals("treasure_container") ? new ItemStack(ModBlocks.TREASURE_CHEST) : source.icon();
            registration.addRecipeCatalyst(icon, adapt(source.id()));
        });

        if (ModConfig.shouldShow()) {
            registration.addRecipeCatalyst(new ItemStack(ModItems.MATERIAL_BOX), MATERIAL_BOX);
        }

        if (JustEnoughVH.vaLoaded()) {
            VaultAdditionsJEIPlugin.registerStatueCatalysts(registration);
        }
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper guiHelper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(makeForgeItemCategory(guiHelper, CATALYSTS, ModBlocks.CATALYST_INFUSION_TABLE));
        registration.addRecipeCategories(makeForgeItemCategory(guiHelper, TOOLS, ModBlocks.TOOL_STATION));
        registration.addRecipeCategories(makeForgeItemCategory(guiHelper, GEAR, ModBlocks.VAULT_FORGE));
        registration.addRecipeCategories(makeForgeItemCategory(guiHelper, TRINKETS, ModBlocks.TRINKET_FORGE));
        registration.addRecipeCategories(makeForgeItemCategory(guiHelper, INSCRIPTIONS, ModBlocks.INSCRIPTION_TABLE));
        registration.addRecipeCategories(makeForgeItemCategory(guiHelper, JEWEL_CRAFTING, ModBlocks.JEWEL_CRAFTING_TABLE));
        registration.addRecipeCategories(makeForgeItemCategory(guiHelper, AUGMENT_STATION, ModBlocks.AUGMENT_STATION));
        registration.addRecipeCategories(makeForgeItemCategory(guiHelper, COMPANION_RELIC, ModBlocks.RELIC_CRAFTING_TABLE));
        registration.addRecipeCategories(makeForgeItemCategory(guiHelper, COMPANION_TRAIL, ModBlocks.RELIC_CRAFTING_TABLE));
        registration.addRecipeCategories(makeLootInfoCategory(guiHelper, MYSTERY_EGG, ModItems.MYSTERY_EGG));
        registration.addRecipeCategories(makeLootInfoCategory(guiHelper, HOSTILE_EGG, ModItems.MYSTERY_HOSTILE_EGG));
        registration.addRecipeCategories(makeLootInfoCategory(guiHelper, VAULT_HOSTILE_EGG, ModItems.VAULT_HOSTILE_EGG));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, BLACK_MARKET, ModBlocks.BLACK_MARKET));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, MOD_BOX, ModItems.MOD_BOX));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, BOUNTY_REWARDS, ModBlocks.BOUNTY_BLOCK));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, SHOP_PEDESTAL, ModBlocks.SHOP_PEDESTAL));
        registration.addRecipeCategories(makeLabeledIngredientPoolCategory(guiHelper, ALTAR_INGREDIENTS, ModBlocks.VAULT_ALTAR));
        registration.addRecipeCategories(makeLabeledIngredientPoolCategory(guiHelper, EXOTIC_ALTAR_INGREDIENTS, ModBlocks.VAULT_ALTAR, new TextComponent("Exotic Ingredients")));
        registration.addRecipeCategories(makeLabeledIngredientPoolCategory(guiHelper, GREED_INGREDIENTS, ModBlocks.VAULT_ALTAR, new TextComponent("Greed Ingredients")));
        registration.addRecipeCategories(makeRecyclerCategory(guiHelper, VAULT_RECYCLER, ModBlocks.VAULT_RECYCLER));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, CHALLENGE_ACTION_LOOT, ModBlocks.RAID_CONTROLLER));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, CHAMPION_LOOT, ModItems.SCAVENGER_TREASURE_GOBLET, new TextComponent("Champion Loot")));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, ROYALE_LOOT, ModBlocks.ROYALE_CRATE, new TextComponent("Royale Loot")));

        List<String> recipeTypes = new ArrayList<>();
        LootSources.sources().forEach((source) -> {
            String[] pathParts = source.id().getPath().split("/");
            if (!recipeTypes.contains(pathParts.length > 2 ? pathParts[0] + "_" + pathParts[1] : source.id().getPath())) {
                recipeTypes.add(pathParts.length > 2 ? pathParts[0] + "_" + pathParts[1] : source.id().getPath());
                ItemLike icon = pathParts[0].equals("treasure_container") ? ModBlocks.TREASURE_CHEST : source.icon().getItem();
                registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, adapt(source.id()), icon, source.name()));
            }
        });

        if (ModConfig.shouldShow()) {
            registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, MATERIAL_BOX, ModItems.MATERIAL_BOX));
        }
        if (JustEnoughVH.vaLoaded()) {
            VaultAdditionsJEIPlugin.registerStatueCategories(registration, guiHelper);
        }

        ItemStack dragonInscription = new ItemStack(ModItems.INSCRIPTION);
        InscriptionData dragonData = InscriptionData.from(dragonInscription); dragonData.setModel(7);
        dragonData.write(dragonInscription);
        registration.addRecipeCategories(new LabeledLootInfoRecipeCategory(guiHelper, DRAGON_GOBLINS, dragonInscription, new TextComponent("Goblin Drops"), OUTPUT));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(CATALYSTS, getForgeRecipes(ModConfigs.CATALYST_RECIPES));
        registration.addRecipes(TOOLS, getForgeRecipes(ModConfigs.TOOL_RECIPES));
        registration.addRecipes(GEAR, getForgeRecipes(ModConfigs.GEAR_RECIPES));
        registration.addRecipes(TRINKETS, getForgeRecipes(ModConfigs.TRINKET_RECIPES));
        registration.addRecipes(INSCRIPTIONS, getForgeRecipes(ModConfigs.INSCRIPTION_RECIPES));
        registration.addRecipes(JEWEL_CRAFTING, getForgeRecipes(ModConfigs.JEWEL_CRAFTING_RECIPES));
        registration.addRecipes(COMPANION_RELIC, getForgeRecipes(ModConfigs.COMPANION_RELIC_CRAFTING));
        registration.addRecipes(COMPANION_TRAIL, getForgeRecipes(ModConfigs.COMPANION_TRAIL_CRAFTING));
        registration.addRecipes(MYSTERY_EGG, getFromPool(ModConfigs.MYSTERY_EGG.POOL));
        registration.addRecipes(HOSTILE_EGG, getFromPool(ModConfigs.MYSTERY_HOSTILE_EGG.POOL));
        registration.addRecipes(VAULT_HOSTILE_EGG, getFromPool(ModConfigs.VAULT_HOSTILE_EGG.POOL));
        registration.addRecipes(BLACK_MARKET, getBlackMarketLoot());
        registration.addRecipes(MOD_BOX, getModBoxLoot());
        registration.addRecipes(BOUNTY_REWARDS, getBountyRewards());
        registration.addRecipes(SHOP_PEDESTAL, getShopPedestalLoot());
        registration.addRecipes(ALTAR_INGREDIENTS, getAltarIngredients(ModConfigs.VAULT_ALTAR_INGREDIENTS.getLEVELS()));
        registration.addRecipes(EXOTIC_ALTAR_INGREDIENTS, getAltarIngredients(ModConfigs.VAULT_ALTAR_INGREDIENTS.getExoticLevels()));
        registration.addRecipes(GREED_INGREDIENTS, getGreedIngredients());
        registration.addRecipes(VAULT_RECYCLER, getRecyclerRecipes());
        registration.addRecipes(CHALLENGE_ACTION_LOOT, getChallengeActionLoot());
        registration.addRecipes(CHAMPION_LOOT, getChampionLoot());
        registration.addRecipes(AUGMENT_STATION, getAugmentRecipes());
        registration.addRecipes(DRAGON_GOBLINS, getDragonGoblinDrops());
        registration.addRecipes(ROYALE_LOOT, getRoyaleLoot());

        LootSources.sources().forEach(source -> registration.addRecipes(adapt(source.id()), getFromSource(source.id())));

        if (ModConfig.shouldShow()) {
            registration.addRecipes(MATERIAL_BOX, getMaterialBoxLoot());
        }

        if (JustEnoughVH.vaLoaded()) {
            // Register Vault Additions recipes in a separate class to avoid ClassNotFoundException
            VaultAdditionsJEIPlugin.registerStatueRecipes(registration);
        }
    }

    @Override
    public @NotNull ResourceLocation getPluginUid() {
        return JustEnoughVH.rl("jei_integration");
    }

    public static LootInfoRecipeCategory makeLootInfoCategory(IGuiHelper guiHelper, RecipeType<LootInfo> recipeType, ItemLike icon) {
        return new LootInfoRecipeCategory(guiHelper, recipeType, new ItemStack(icon), icon.asItem().getName(new ItemStack(icon)));
    }

    public static LabeledLootInfoRecipeCategory makeLabeledLootInfoCategory(IGuiHelper guiHelper, RecipeType<LabeledLootInfo> recipeType, ItemLike icon) {
        return new LabeledLootInfoRecipeCategory(guiHelper, recipeType, new ItemStack(icon), OUTPUT);
    }

    public static LabeledLootInfoRecipeCategory makeLabeledLootInfoCategory(IGuiHelper guiHelper, RecipeType<LabeledLootInfo> recipeType, ItemLike icon, Component title) {
        return new LabeledLootInfoRecipeCategory(guiHelper, recipeType, new ItemStack(icon), title, OUTPUT);
    }

    public static LabeledLootInfoRecipeCategory makeLabeledIngredientPoolCategory(IGuiHelper guiHelper, RecipeType<LabeledLootInfo> recipeType, ItemLike icon) {
        return new LabeledLootInfoRecipeCategory(guiHelper, recipeType, new ItemStack(icon), INPUT);
    }

    public static LabeledLootInfoRecipeCategory makeLabeledIngredientPoolCategory(IGuiHelper guiHelper, RecipeType<LabeledLootInfo> recipeType, ItemLike icon, Component titleComponent) {
        return new LabeledLootInfoRecipeCategory(guiHelper, recipeType, new ItemStack(icon), titleComponent, INPUT);
    }

    public static VaultRecyclerRecipeCategory makeRecyclerCategory(IGuiHelper guiHelper, RecipeType<RecyclerRecipe> recipeType, ItemLike icon) {
        return new VaultRecyclerRecipeCategory(guiHelper, recipeType);
    }

    public static ForgeItemRecipeCategory makeForgeItemCategory(IGuiHelper guiHelper, RecipeType<ForgeItem> recipeType, ItemLike icon) {
        return new ForgeItemRecipeCategory(guiHelper, recipeType, new ItemStack(icon));
    }
}