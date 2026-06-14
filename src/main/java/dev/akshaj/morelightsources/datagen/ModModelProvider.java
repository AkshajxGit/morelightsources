package dev.akshaj.morelightsources.datagen;

import dev.akshaj.morelightsources.block.ModBlocks;
import dev.akshaj.morelightsources.block.custom.ListeningLampBlock;
import dev.akshaj.morelightsources.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.resources.Identifier;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        blockStateModelGenerator.createCampfires(ModBlocks.COPPER_CAMPFIRE);
        blockStateModelGenerator.createFloorFireModels(ModBlocks.COPPER_FIRE);
        blockStateModelGenerator.createSideFireModels(ModBlocks.COPPER_FIRE);
        blockStateModelGenerator.createTopFireModels(ModBlocks.COPPER_FIRE);
        blockStateModelGenerator.createFloorFireModels(ModBlocks.ENDER_FIRE);
        blockStateModelGenerator.createSideFireModels(ModBlocks.ENDER_FIRE);
        blockStateModelGenerator.createTopFireModels(ModBlocks.ENDER_FIRE);
        blockStateModelGenerator.createCampfires(ModBlocks.ENDER_CAMPFIRE);
        blockStateModelGenerator.createLantern(ModBlocks.ENDER_LANTERN);
        blockStateModelGenerator.createNormalTorch(ModBlocks.ENDER_TORCH, ModBlocks.ENDER_WALL_TORCH);
        blockStateModelGenerator.createTrivialCube(ModBlocks.MAGNESIUM_BLOCK);
        blockStateModelGenerator.createTrivialCube(ModBlocks.MAGNESIUM_ORE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.DEEPSLATE_MAGNESIUM_ORE);
        blockStateModelGenerator.createFloorFireModels(ModBlocks.MAGNESIUM_FIRE);
        blockStateModelGenerator.createSideFireModels(ModBlocks.MAGNESIUM_FIRE);
        blockStateModelGenerator.createTopFireModels(ModBlocks.MAGNESIUM_FIRE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.PERIDOTITE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.DOLOMITE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.MAGNESITE_BLOCK);
        blockStateModelGenerator.createTrivialCube(ModBlocks.BUDDING_MAGNESITE);
        blockStateModelGenerator.createAmethystCluster(ModBlocks.SMALL_MAGNESITE_BUD);
        blockStateModelGenerator.createAmethystCluster(ModBlocks.MEDIUM_MAGNESITE_BUD);
        blockStateModelGenerator.createAmethystCluster(ModBlocks.LARGE_MAGNESITE_BUD);
        blockStateModelGenerator.createAmethystCluster(ModBlocks.MAGNESITE_CLUSTER);
        blockStateModelGenerator.createCampfires(ModBlocks.MAGNESIUM_CAMPFIRE);
        blockStateModelGenerator.createLantern(ModBlocks.MAGNESIUM_LANTERN);
        blockStateModelGenerator.createNormalTorch(ModBlocks.MAGNESIUM_TORCH, ModBlocks.MAGNESIUM_WALL_TORCH);
        blockStateModelGenerator.createLantern(ModBlocks.RED_CHINESE_LANTERN);
        blockStateModelGenerator.createLantern(ModBlocks.BLUE_CHINESE_LANTERN);
        blockStateModelGenerator.createLantern(ModBlocks.SAKURA_LANTERN);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(ModItems.MAGNESIUM_INGOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.MAGNESIUM_NUGGET, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.RAW_MAGNESIUM, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.MAGNESITE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.MAGNESITE_TUNER, ModelTemplates.FLAT_ITEM);
    }
}
