package dev.akshaj.morelightsources.util;

import dev.akshaj.morelightsources.MoreLightSources;
import dev.akshaj.morelightsources.datagen.ModRecipeProvider;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.block.Block;

import javax.swing.text.html.HTML;

public class ModTags {
    public class Blocks {
        public static final TagKey<Block> COPPER_FIRE_BASE_BLOCKS = create("copper_fire_base_blocks");
        public static final TagKey<Block> ENDER_FIRE_BASE_BLOCKS = create("ender_fire_base_blocks");
        public static final TagKey<Block> MAGNESIUM_FIRE_BASE_BLOCKS = create("magnesium_fire_base_blocks");
        public static final TagKey<Block> BRAZIERS = create("braziers");
        public static final TagKey<Block> RESONANCE = create("resonance");
        private static TagKey<Block> create(final String name) {
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("morelightsources", name));
        }
    }

    public class Items {
        private static TagKey<Item> create(final String name) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("morelightsources", name));
        }
    }

    public static class Trades {
        public static final TagKey<VillagerTrade> LIGHTSMITH_LEVEL_1 = createTag("lightsmith/level_1");
        public static final TagKey<VillagerTrade> LIGHTSMITH_LEVEL_2 = createTag("lightsmith/level_2");
        public static final TagKey<VillagerTrade> LIGHTSMITH_LEVEL_3 = createTag("lightsmith/level_3");
        public static final TagKey<VillagerTrade> LIGHTSMITH_LEVEL_4 = createTag("lightsmith/level_4");
        public static final TagKey<VillagerTrade> LIGHTSMITH_LEVEL_5 = createTag("lightsmith/level_5");


        private static TagKey<VillagerTrade> createTag(String name) {
            return TagKey.create(Registries.VILLAGER_TRADE, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name));
        }
    }
}
