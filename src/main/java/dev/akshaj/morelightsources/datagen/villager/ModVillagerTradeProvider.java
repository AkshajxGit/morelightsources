package dev.akshaj.morelightsources.datagen.villager;

import dev.akshaj.morelightsources.MoreLightSources;
import dev.akshaj.morelightsources.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;

import java.util.List;
import java.util.Optional;

public class ModVillagerTradeProvider {

    public static final ResourceKey<VillagerTrade> LIGHTSMITH_1_TORCH = createKey("lightsmith/1/torch");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_1_SOUL_TORCH = createKey("lightsmith/1/soul_torch");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_1_COPPER_TORCH = createKey("lightsmith/1/copper_torch");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_1_ENDER_TORCH = createKey("lightsmith/1/ender_torch");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_1_MAGNESIUM_TORCH = createKey("lightsmith/1/magnesium_torch");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_1_CANDLE = createKey("lightsmith/1/candle");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_2_LANTERN = createKey("lightsmith/2/lantern");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_2_SOUL_LANTERN = createKey("lightsmith/2/soul_lantern");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_2_ENDER_LANTERN = createKey("lightsmith/2/ender_lantern");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_2_MAGNESIUM_LANTERN = createKey("lightsmith/2/magnesium_lantern");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_2_CANDLE_LANTERN = createKey("lightsmith/2/candle_lantern");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_2_FIREFLY_JAR = createKey("lightsmith/2/firefly_jar");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_3_CAMPFIRE = createKey("lightsmith/3/campfire");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_3_SOUL_CAMPFIRE = createKey("lightsmith/3/soul_campfire");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_3_COPPER_CAMPFIRE = createKey("lightsmith/3/copper_campfire");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_3_ENDER_CAMPFIRE = createKey("lightsmith/3/ender_campfire");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_3_MAGNESIUM_CAMPFIRE = createKey("lightsmith/3/magnesium_campfire");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_3_BRAZIER = createKey("lightsmith/3/brazier");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_3_SOUL_BRAZIER = createKey("lightsmith/3/soul_brazier");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_3_COPPER_BRAZIER = createKey("lightsmith/3/copper_brazier");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_3_ENDER_BRAZIER = createKey("lightsmith/3/ender_brazier");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_3_MAGNESIUM_BRAZIER = createKey("lightsmith/3/magnesium_brazier");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_4_AUTUMN_LANTERN = createKey("lightsmith/4/autumn_lantern");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_4_SAKURA_LANTERN = createKey("lightsmith/4/sakura_lantern");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_4_RED_CHINESE_LANTERN = createKey("lightsmith/4/red_chinese_lantern");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_4_BLUE_CHINESE_LANTERN = createKey("lightsmith/4/blue_chinese_lantern");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_4_HURRICANE_LANTERN = createKey("lightsmith/4/hurricane_lantern");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_4_CAT_LANTERN = createKey("lightsmith/4/cat_lantern");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_4_SPOOKY_LANTERN = createKey("lightsmith/4/spooky_lantern");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_4_SCONCE = createKey("lightsmith/4/sconce");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_4_SOUL_SCONCE = createKey("lightsmith/4/soul_sconce");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_4_COPPER_SCONCE = createKey("lightsmith/4/copper_sconce");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_4_ENDER_SCONCE = createKey("lightsmith/4/ender_sconce");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_4_MAGNESIUM_SCONCE = createKey("lightsmith/4/magnesium_sconce");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_5_LISTENING_LAMP = createKey("lightsmith/5/listening_lamp");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_5_DYEABLE_LAMP = createKey("lightsmith/5/dyeable_lamp");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_5_MAGNESITE_LIGHT_GLASS = createKey("lightsmith/5/magnesite_light_glass");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_5_WOLF_STATUE = createKey("lightsmith/5/wolf_statue");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_5_VILLAGER_STATUE = createKey("lightsmith/5/villager_statue");
    public static final ResourceKey<VillagerTrade> LIGHTSMITH_5_HORSE_STATUE = createKey("lightsmith/5/horse_statue");

    @SuppressWarnings("deprecation")
    public static void bootstrap(BootstrapContext<VillagerTrade> context) {
        register(context, LIGHTSMITH_1_TORCH, new VillagerTrade(
                new TradeCost(Items.EMERALD, 2),
                new ItemStackTemplate(Items.TORCH, 4),
                12, 19, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_1_SOUL_TORCH, new VillagerTrade(
                new TradeCost(Items.EMERALD, 2),
                new ItemStackTemplate(Items.SOUL_TORCH, 4),
                12, 19, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_1_COPPER_TORCH, new VillagerTrade(
                new TradeCost(Items.EMERALD, 2),
                new ItemStackTemplate(Items.COPPER_TORCH, 4),
                12, 19, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_1_ENDER_TORCH, new VillagerTrade(
                new TradeCost(Items.EMERALD, 2),
                new ItemStackTemplate(Item.byBlock(ModBlocks.ENDER_TORCH), 4),
                12, 19, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_1_MAGNESIUM_TORCH, new VillagerTrade(
                new TradeCost(Items.EMERALD, 2),
                new ItemStackTemplate(Item.byBlock(ModBlocks.MAGNESIUM_TORCH), 4),
                12, 19, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_1_CANDLE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 1),
                new ItemStackTemplate(Items.CANDLE, 4),
                12, 19, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_2_LANTERN, new VillagerTrade(
                new TradeCost(Items.EMERALD, 3),
                new ItemStackTemplate(Items.LANTERN, 2),
                12, 39, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_2_SOUL_LANTERN, new VillagerTrade(
                new TradeCost(Items.EMERALD, 3),
                new ItemStackTemplate(Items.SOUL_LANTERN, 2),
                12, 39, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_2_ENDER_LANTERN, new VillagerTrade(
                new TradeCost(Items.EMERALD, 4),
                new ItemStackTemplate(Item.byBlock(ModBlocks.ENDER_LANTERN), 2),
                12, 39, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_2_MAGNESIUM_LANTERN, new VillagerTrade(
                new TradeCost(Items.EMERALD, 4),
                new ItemStackTemplate(Item.byBlock(ModBlocks.MAGNESIUM_LANTERN), 2),
                12, 39, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_2_CANDLE_LANTERN, new VillagerTrade(
                new TradeCost(Items.EMERALD, 4),
                new ItemStackTemplate(Item.byBlock(ModBlocks.CANDLE_LANTERN), 2),
                12, 39, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_2_FIREFLY_JAR, new VillagerTrade(
                new TradeCost(Items.EMERALD, 5),
                new ItemStackTemplate(Item.byBlock(ModBlocks.FIREFLY_JAR), 1),
                12, 39, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_3_CAMPFIRE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 4),
                new ItemStackTemplate(Items.CAMPFIRE, 1),
                12, 59, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_3_SOUL_CAMPFIRE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 4),
                new ItemStackTemplate(Items.SOUL_CAMPFIRE, 1),
                12, 59, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_3_COPPER_CAMPFIRE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 5),
                new ItemStackTemplate(Item.byBlock(ModBlocks.COPPER_CAMPFIRE), 1),
                12, 59, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_3_ENDER_CAMPFIRE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 5),
                new ItemStackTemplate(Item.byBlock(ModBlocks.ENDER_CAMPFIRE), 1),
                12, 59, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_3_MAGNESIUM_CAMPFIRE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 5),
                new ItemStackTemplate(Item.byBlock(ModBlocks.MAGNESIUM_CAMPFIRE), 1),
                12, 59, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_3_BRAZIER, new VillagerTrade(
                new TradeCost(Items.EMERALD, 5),
                new ItemStackTemplate(Item.byBlock(ModBlocks.BRAZIER), 1),
                12, 59, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_3_SOUL_BRAZIER, new VillagerTrade(
                new TradeCost(Items.EMERALD, 5),
                new ItemStackTemplate(Item.byBlock(ModBlocks.SOUL_BRAZIER), 1),
                12, 59, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_3_COPPER_BRAZIER, new VillagerTrade(
                new TradeCost(Items.EMERALD, 6),
                new ItemStackTemplate(Item.byBlock(ModBlocks.COPPER_BRAZIER), 1),
                12, 59, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_3_ENDER_BRAZIER, new VillagerTrade(
                new TradeCost(Items.EMERALD, 6),
                new ItemStackTemplate(Item.byBlock(ModBlocks.ENDER_BRAZIER), 1),
                12, 59, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_3_MAGNESIUM_BRAZIER, new VillagerTrade(
                new TradeCost(Items.EMERALD, 6),
                new ItemStackTemplate(Item.byBlock(ModBlocks.MAGNESIUM_BRAZIER), 1),
                12, 59, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_4_AUTUMN_LANTERN, new VillagerTrade(
                new TradeCost(Items.EMERALD, 6),
                new ItemStackTemplate(Item.byBlock(ModBlocks.AUTUMN_LANTERN), 1),
                12, 99, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_4_SAKURA_LANTERN, new VillagerTrade(
                new TradeCost(Items.EMERALD, 6),
                new ItemStackTemplate(Item.byBlock(ModBlocks.SAKURA_LANTERN), 1),
                12, 99, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_4_RED_CHINESE_LANTERN, new VillagerTrade(
                new TradeCost(Items.EMERALD, 6),
                new ItemStackTemplate(Item.byBlock(ModBlocks.RED_CHINESE_LANTERN), 1),
                12, 99, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_4_BLUE_CHINESE_LANTERN, new VillagerTrade(
                new TradeCost(Items.EMERALD, 6),
                new ItemStackTemplate(Item.byBlock(ModBlocks.BLUE_CHINESE_LANTERN), 1),
                12, 99, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_4_HURRICANE_LANTERN, new VillagerTrade(
                new TradeCost(Items.EMERALD, 7),
                new ItemStackTemplate(Item.byBlock(ModBlocks.HURRICANE_LANTERN), 1),
                12, 99, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_4_CAT_LANTERN, new VillagerTrade(
                new TradeCost(Items.EMERALD, 7),
                new ItemStackTemplate(Item.byBlock(ModBlocks.CAT_LANTERN), 1),
                12, 99, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_4_SPOOKY_LANTERN, new VillagerTrade(
                new TradeCost(Items.EMERALD, 7),
                new ItemStackTemplate(Item.byBlock(ModBlocks.SPOOKY_LANTERN), 1),
                12, 99, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_4_SCONCE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 5),
                new ItemStackTemplate(Item.byBlock(ModBlocks.SCONCE), 2),
                12, 99, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_4_SOUL_SCONCE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 5),
                new ItemStackTemplate(Item.byBlock(ModBlocks.SOUL_SCONCE), 2),
                12, 99, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_4_COPPER_SCONCE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 6),
                new ItemStackTemplate(Item.byBlock(ModBlocks.COPPER_SCONCE), 2),
                12, 99, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_4_ENDER_SCONCE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 6),
                new ItemStackTemplate(Item.byBlock(ModBlocks.ENDER_SCONCE), 2),
                12, 99, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_4_MAGNESIUM_SCONCE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 6),
                new ItemStackTemplate(Item.byBlock(ModBlocks.MAGNESIUM_SCONCE), 2),
                12, 99, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_5_LISTENING_LAMP, new VillagerTrade(
                new TradeCost(Items.EMERALD, 10),
                new ItemStackTemplate(Item.byBlock(ModBlocks.LISTENING_LAMP), 1),
                12, 150, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_5_DYEABLE_LAMP, new VillagerTrade(
                new TradeCost(Items.EMERALD, 8),
                new ItemStackTemplate(Item.byBlock(ModBlocks.DYEABLE_LAMP), 1),
                12, 150, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_5_MAGNESITE_LIGHT_GLASS, new VillagerTrade(
                new TradeCost(Items.EMERALD, 8),
                new ItemStackTemplate(Item.byBlock(ModBlocks.MAGNESITE_LIGHT_GLASS), 2),
                12, 150, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_5_WOLF_STATUE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 12),
                new ItemStackTemplate(Item.byBlock(ModBlocks.WOLF_STATUE), 1),
                12, 150, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_5_VILLAGER_STATUE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 12),
                new ItemStackTemplate(Item.byBlock(ModBlocks.VILLAGER_STATUE), 1),
                12, 150, 0.05f,
                Optional.empty(), List.of()));

        register(context, LIGHTSMITH_5_HORSE_STATUE, new VillagerTrade(
                new TradeCost(Items.EMERALD, 12),
                new ItemStackTemplate(Item.byBlock(ModBlocks.HORSE_STATUE), 1),
                12, 150, 0.05f,
                Optional.empty(), List.of()));
    }


    private static ResourceKey<VillagerTrade> createKey(String name) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name));
    }

    private static void register(BootstrapContext<VillagerTrade> context, ResourceKey<VillagerTrade> resourceKey, VillagerTrade trade) {
        context.register(resourceKey, trade);
    }
}