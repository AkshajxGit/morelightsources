package dev.akshaj.morelightsources.item;

import dev.akshaj.morelightsources.MoreLightSources;
import dev.akshaj.morelightsources.block.ModBlocks;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModItemGroups {

    public static final CreativeModeTab MORE_LIGHT_SOURCES_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "more_light_sources"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.BRAZIER))
                    .title(Component.translatable("creativetab.morelightsources.more_light_sources"))
                    .displayItems((parameters, entries) -> {
                        entries.accept(ModBlocks.BRAZIER);
                        entries.accept(ModBlocks.SOUL_BRAZIER);
                        entries.accept(ModBlocks.COPPER_BRAZIER);
                        entries.accept(ModBlocks.ENDER_BRAZIER);
                        entries.accept(ModBlocks.MAGNESIUM_BRAZIER);
                        entries.accept(ModBlocks.COPPER_CAMPFIRE);
                        entries.accept(ModBlocks.ENDER_CAMPFIRE);
                        entries.accept(ModBlocks.ENDER_LANTERN);
                        entries.accept(ModBlocks.ENDER_TORCH);
                        entries.accept(ModBlocks.EMPTY_JAR);
                        entries.accept(ModBlocks.FIREFLY_JAR);
                        entries.accept(ModBlocks.MAGNESIUM_ORE);
                        entries.accept(ModBlocks.DEEPSLATE_MAGNESIUM_ORE);
                        entries.accept(ModBlocks.MAGNESIUM_BLOCK);
                        entries.accept(ModBlocks.MAGNESITE_BLOCK);
                        entries.accept(ModBlocks.MAGNESITE_CLUSTER);
                        entries.accept(ModBlocks.SMALL_MAGNESITE_BUD);
                        entries.accept(ModBlocks.MEDIUM_MAGNESITE_BUD);
                        entries.accept(ModBlocks.LARGE_MAGNESITE_BUD);
                        entries.accept(ModItems.RAW_MAGNESIUM);
                        entries.accept(ModItems.MAGNESIUM_INGOT);
                        entries.accept(ModItems.MAGNESIUM_NUGGET);
                        entries.accept(ModItems.MAGNESITE_SHARD);
                        entries.accept(ModBlocks.MAGNESIUM_CAMPFIRE);
                        entries.accept(ModBlocks.MAGNESIUM_LANTERN);
                        entries.accept(ModBlocks.MAGNESIUM_TORCH);
                        entries.accept(ModItems.MAGNESITE_TUNER);
                        entries.accept(ModBlocks.MAGNESITE_LIGHT_GLASS);
                        entries.accept(ModBlocks.CANDLE_LANTERN);
                        entries.accept(ModBlocks.SPOOKY_LANTERN);
                        entries.accept(ModBlocks.CAT_LANTERN);
                        entries.accept(ModBlocks.AUTUMN_LANTERN);
                        entries.accept(ModBlocks.RED_CHINESE_LANTERN);
                        entries.accept(ModBlocks.BLUE_CHINESE_LANTERN);
                        entries.accept(ModBlocks.SAKURA_LANTERN);
                        entries.accept(ModBlocks.HURRICANE_LANTERN);
                        entries.accept(ModBlocks.LISTENING_LAMP);
                        entries.accept(ModBlocks.WOLF_STATUE);
                        entries.accept(ModBlocks.VILLAGER_STATUE);
                        entries.accept(ModBlocks.HORSE_STATUE);
                        entries.accept(ModBlocks.SCONCE);
                        entries.accept(ModBlocks.SOUL_SCONCE);
                        entries.accept(ModBlocks.COPPER_SCONCE);
                        entries.accept(ModBlocks.ENDER_SCONCE);
                        entries.accept(ModBlocks.MAGNESIUM_SCONCE);
                        entries.accept(ModBlocks.DYEABLE_LAMP);
                        entries.accept(ModItems.RESONANCE_BUCKET);
                    })
                    .build()
    );

    public static void registerItemGroups() {
        MoreLightSources.LOGGER.info("Registering Item Groups for More Light Sources");
    }
}