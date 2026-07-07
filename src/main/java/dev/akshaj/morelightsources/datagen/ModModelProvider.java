package dev.akshaj.morelightsources.datagen;

import com.azure.json.models.JsonElement;
import com.azure.json.models.JsonObject;
import com.ibm.icu.text.Normalizer2;
import dev.akshaj.morelightsources.block.ModBlocks;
import dev.akshaj.morelightsources.block.custom.DyeableLampBlock;
import dev.akshaj.morelightsources.block.custom.ListeningLampBlock;
import dev.akshaj.morelightsources.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.Optional;

import static net.minecraft.client.data.models.BlockModelGenerators.createSimpleBlock;
import static net.minecraft.client.data.models.BlockModelGenerators.plainVariant;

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
        createSconce(blockStateModelGenerator, ModBlocks.SOUL_SCONCE, ModBlocks.SOUL_WALL_SCONCE, Identifier.fromNamespaceAndPath("minecraft", "block/soul_torch"), Identifier.fromNamespaceAndPath("morelightsources", "block/soul_sconce"));
        createSconce(blockStateModelGenerator, ModBlocks.COPPER_SCONCE, ModBlocks.COPPER_WALL_SCONCE, Identifier.fromNamespaceAndPath("minecraft", "block/copper_torch"), Identifier.fromNamespaceAndPath("morelightsources", "block/copper_sconce"));
        createSconce(blockStateModelGenerator, ModBlocks.ENDER_SCONCE, ModBlocks.ENDER_WALL_SCONCE, Identifier.fromNamespaceAndPath("morelightsources", "block/ender_torch"), Identifier.fromNamespaceAndPath("morelightsources", "block/ender_sconce"));
        createSconce(blockStateModelGenerator, ModBlocks.MAGNESIUM_SCONCE, ModBlocks.MAGNESIUM_WALL_SCONCE, Identifier.fromNamespaceAndPath("morelightsources", "block/magnesium_torch"), Identifier.fromNamespaceAndPath("morelightsources", "block/magnesium_sconce"));
        blockStateModelGenerator.createMultiface(ModBlocks.LIGHTWORKS_TABLE);
    }

    /**
     * Generates blockstates and models for a custom Sconce with a specific texture.
     *
     * @param generator    The BlockModelGenerators instance.
     * @param ground       The standing sconce block.
     * @param wall         The wall-mounted sconce block.
     * @param torchTexture The specific Identifier for the torch texture to use.
     */
    public final void createSconce(BlockModelGenerators generator, Block ground, Block wall, Identifier torchTexture, Identifier itemTexture) {
        TextureMapping textures = new TextureMapping().put(TextureSlot.TORCH, new Material(torchTexture));
        ModelTemplate sconceTemplate = new ModelTemplate(Optional.of(Identifier.fromNamespaceAndPath("morelightsources", "block/sconce_parent")), Optional.empty(), TextureSlot.TORCH);
        ModelTemplate sconceWallTemplate = new ModelTemplate(Optional.of(Identifier.fromNamespaceAndPath("morelightsources", "block/sconce_wall_parent")), Optional.empty(), TextureSlot.TORCH);
        generator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ground, BlockModelGenerators.plainVariant(sconceTemplate.create(ground, textures, generator.modelOutput))));
        PropertyDispatch<VariantMutator> rotationTorch = PropertyDispatch.modify(BlockStateProperties.HORIZONTAL_FACING).select(Direction.EAST, BlockModelGenerators.NOP).select(Direction.SOUTH, BlockModelGenerators.Y_ROT_90).select(Direction.WEST, BlockModelGenerators.Y_ROT_180).select(Direction.NORTH, BlockModelGenerators.Y_ROT_270);
        generator.blockStateOutput.accept(MultiVariantGenerator.dispatch(wall, BlockModelGenerators.plainVariant(sconceWallTemplate.create(wall, textures, generator.modelOutput))).with(rotationTorch));
        generator.registerSimpleItemModel(ground, itemTexture);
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
