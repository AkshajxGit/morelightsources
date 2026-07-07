package dev.akshaj.morelightsources.item;

import dev.akshaj.morelightsources.MoreLightSources;
import dev.akshaj.morelightsources.fluid.ModFluids;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.function.Function;

public class ModItems {

    public static final Item MAGNESIUM_INGOT = registerItem("magnesium_ingot", Item::new);
    public static final Item MAGNESIUM_NUGGET = registerItem("magnesium_nugget", Item::new);
    public static final Item RAW_MAGNESIUM = registerItem("raw_magnesium", Item::new);
    public static final Item MAGNESITE_SHARD = registerItem("magnesite_shard", Item::new);
    public static final Item MAGNESITE_TUNER = registerItem("magnesite_tuner", properties -> new Item(properties.durability(64)));
    public static final Item RESONANCE_BUCKET = registerItem("resonance_bucket", properties -> new BucketItem(ModFluids.RESONANCE, properties.stacksTo(1)));

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name)))));
    }

    public static void registerItems() {
        MoreLightSources.LOGGER.info("Registering Items for More Light Sources");
    }
}
