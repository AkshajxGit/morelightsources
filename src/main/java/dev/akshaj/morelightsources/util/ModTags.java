package dev.akshaj.morelightsources.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import javax.swing.text.html.HTML;

public class ModTags {
    public class Blocks {
        public static final TagKey<Block> COPPER_FIRE_BASE_BLOCKS = create("copper_fire_base_blocks");
        public static final TagKey<Block> ENDER_FIRE_BASE_BLOCKS = create("ender_fire_base_blocks");
        public static final TagKey<Block> MAGNESIUM_FIRE_BASE_BLOCKS = create("magnesium_fire_base_blocks");
        public static final TagKey<Block> BRAZIERS = create("braziers");
        private static TagKey<Block> create(final String name) {
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("morelightsources", name));
        }
    }

    public class Items {
        private static TagKey<Item> create(final String name) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("morelightsources", name));
        }
    }
}
