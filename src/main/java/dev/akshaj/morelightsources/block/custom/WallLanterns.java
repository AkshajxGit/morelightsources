package dev.akshaj.morelightsources.block.custom;

import dev.akshaj.morelightsources.MoreLightSources;
import dev.akshaj.morelightsources.block.ModBlocks;
import io.github.thepoultryman.walllanterns.fabric.WallLanternsEntrypoint;
import io.github.thepoultryman.walllanterns.fabric.WallLanternsRegistry;
import net.minecraft.resources.Identifier;

public class WallLanterns implements WallLanternsEntrypoint {
    @Override
    public void registerLanterns(WallLanternsRegistry wallLanternsRegistry) {
        wallLanternsRegistry.registerLantern(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "ender_lantern"), ModBlocks.ENDER_LANTERN.asItem());
        wallLanternsRegistry.registerLantern(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "magnesium_lantern"), ModBlocks.MAGNESIUM_LANTERN.asItem());
        wallLanternsRegistry.registerLantern(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "candle_lantern"), ModBlocks.CANDLE_LANTERN.asItem());
        wallLanternsRegistry.registerLantern(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "spooky_lantern"), ModBlocks.SPOOKY_LANTERN.asItem());
        wallLanternsRegistry.registerLantern(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "cat_lantern"), ModBlocks.CAT_LANTERN.asItem());
        wallLanternsRegistry.registerLantern(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "autumn_lantern"), ModBlocks.AUTUMN_LANTERN.asItem());
        wallLanternsRegistry.registerLantern(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "red_chinese_lantern"), ModBlocks.RED_CHINESE_LANTERN.asItem());
        wallLanternsRegistry.registerLantern(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "blue_chinese_lantern"), ModBlocks.BLUE_CHINESE_LANTERN.asItem());
        wallLanternsRegistry.registerLantern(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "sakura_lantern"), ModBlocks.SAKURA_LANTERN.asItem());
        wallLanternsRegistry.registerLantern(Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "hurricane_lantern"), ModBlocks.HURRICANE_LANTERN.asItem());
    }
}
