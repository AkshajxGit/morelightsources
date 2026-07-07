package dev.akshaj.morelightsources.villager;

import com.google.common.collect.ImmutableSet;
import dev.akshaj.morelightsources.MoreLightSources;
import dev.akshaj.morelightsources.block.ModBlocks;
import dev.akshaj.morelightsources.datagen.villager.ModTradeSetProvider;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.fabricmc.fabric.api.object.builder.v1.world.poi.PoiHelper;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.level.block.Block;

public class ModVillagers {
    public static final ResourceKey<PoiType> LIGHTSMITH_POI_KEY = registerPoiKey("lightsmith_poi");
    public static final PoiType LIGHTSMITH_POI = registerPOI("lightsmith_poi", ModBlocks.LIGHTWORKS_TABLE);

    public static final ResourceKey<VillagerProfession> LIGHTSMITH_KEY =
            ResourceKey.create(Registries.VILLAGER_PROFESSION, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "lightsmith"));
    public static final VillagerProfession LIGHTSMITH = registerVillagerProfession("lightsmith", new VillagerProfession(
            Component.literal("lighsmith"), holder -> holder.is(LIGHTSMITH_POI_KEY), holder -> holder.is(LIGHTSMITH_POI_KEY),
            ImmutableSet.of(), ImmutableSet.of(), SoundEvents.VILLAGER_WORK_LIBRARIAN, Int2ObjectMap.ofEntries(
            Int2ObjectMap.entry(1, ModTradeSetProvider.LIGHTSMITH_LEVEL_1),
            Int2ObjectMap.entry(2, ModTradeSetProvider.LIGHTSMITH_LEVEL_2),
            Int2ObjectMap.entry(3, ModTradeSetProvider.LIGHTSMITH_LEVEL_3),
            Int2ObjectMap.entry(4, ModTradeSetProvider.LIGHTSMITH_LEVEL_4),
            Int2ObjectMap.entry(5, ModTradeSetProvider.LIGHTSMITH_LEVEL_5))));


    private static VillagerProfession registerVillagerProfession(String name, VillagerProfession profession) {
        return Registry.register(BuiltInRegistries.VILLAGER_PROFESSION, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name), profession);
    }

    private static PoiType registerPOI(String name, Block block) {
        return PoiHelper.register(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name),
                1, 1, block);
    }

    private static ResourceKey<PoiType> registerPoiKey(String name) {
        return ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name));
    }

    public static void registerVillagers() {
        MoreLightSources.LOGGER.info("Registering Villagers and POIs for More Light Sources");
    }
}