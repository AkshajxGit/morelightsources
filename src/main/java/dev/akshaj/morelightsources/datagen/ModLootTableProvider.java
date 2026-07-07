package dev.akshaj.morelightsources.datagen;

import dev.akshaj.morelightsources.block.ModBlocks;
import dev.akshaj.morelightsources.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootSubProvider {
    public ModLootTableProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.BRAZIER);
        dropSelf(ModBlocks.SOUL_BRAZIER);
        dropSelf(ModBlocks.COPPER_BRAZIER);
        dropSelf(ModBlocks.COPPER_CAMPFIRE);
        dropSelf(ModBlocks.EMPTY_JAR);
        dropSelf(ModBlocks.FIREFLY_JAR);
        dropSelf(ModBlocks.ENDER_BRAZIER);
        dropSelf(ModBlocks.MAGNESIUM_BRAZIER);
        dropSelf(ModBlocks.ENDER_CAMPFIRE);
        dropSelf(ModBlocks.MAGNESIUM_CAMPFIRE);
        dropSelf(ModBlocks.ENDER_LANTERN);
        dropSelf(ModBlocks.MAGNESIUM_LANTERN);
        dropSelf(ModBlocks.CANDLE_LANTERN);
        dropSelf(ModBlocks.SPOOKY_LANTERN);
        dropSelf(ModBlocks.CAT_LANTERN);
        dropSelf(ModBlocks.AUTUMN_LANTERN);
        dropSelf(ModBlocks.MAGNESIUM_TORCH);
        dropSelf(ModBlocks.RED_CHINESE_LANTERN);
        dropSelf(ModBlocks.BLUE_CHINESE_LANTERN);
        dropSelf(ModBlocks.SAKURA_LANTERN);
        dropSelf(ModBlocks.HURRICANE_LANTERN);
        dropSelf(ModBlocks.LISTENING_LAMP);
        dropSelf(ModBlocks.ENDER_TORCH);
        dropOther(ModBlocks.ENDER_WALL_TORCH, ModBlocks.ENDER_TORCH);
        dropSelf(ModBlocks.MAGNESIUM_BLOCK);
        dropSelf(ModBlocks.SCONCE);
        dropOther(ModBlocks.WALL_SCONCE, ModBlocks.SCONCE);
        dropSelf(ModBlocks.SOUL_SCONCE);
        dropOther(ModBlocks.SOUL_WALL_SCONCE, ModBlocks.SOUL_SCONCE);
        dropSelf(ModBlocks.COPPER_SCONCE);
        dropOther(ModBlocks.COPPER_WALL_SCONCE, ModBlocks.COPPER_SCONCE);
        dropSelf(ModBlocks.ENDER_SCONCE);
        dropOther(ModBlocks.ENDER_WALL_SCONCE, ModBlocks.ENDER_SCONCE);
        dropSelf(ModBlocks.MAGNESIUM_SCONCE);
        dropOther(ModBlocks.MAGNESIUM_WALL_SCONCE, ModBlocks.MAGNESIUM_SCONCE);
        add(ModBlocks.MAGNESIUM_ORE, block -> createOreDrop(block, ModItems.RAW_MAGNESIUM));
        add(ModBlocks.DEEPSLATE_MAGNESIUM_ORE, block -> createOreDrop(block, ModItems.RAW_MAGNESIUM));
        dropSelf(ModBlocks.PERIDOTITE);
        dropSelf(ModBlocks.DOLOMITE);
        dropSelf(ModBlocks.MAGNESITE_BLOCK);
        excludeFromStrictValidation(ModBlocks.BUDDING_MAGNESITE);
        dropWhenSilkTouch(ModBlocks.SMALL_MAGNESITE_BUD);
        dropWhenSilkTouch(ModBlocks.MEDIUM_MAGNESITE_BUD);
        dropWhenSilkTouch(ModBlocks.LARGE_MAGNESITE_BUD);
        dropWhenSilkTouch(ModBlocks.MAGNESITE_LIGHT_GLASS);
        add(ModBlocks.MAGNESITE_CLUSTER, block -> createSilkTouchDispatchTable(
                block,
                applyExplosionDecay(block,
                        LootItem.lootTableItem(ModItems.MAGNESITE_SHARD)
                                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(4.0f)))
                                .apply(ApplyBonusCount.addOreBonusCount(registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE)))
                )
        ));
        dropSelf(ModBlocks.WOLF_STATUE);
        dropSelf(ModBlocks.VILLAGER_STATUE);
        dropSelf(ModBlocks.HORSE_STATUE);
        dropSelf(ModBlocks.DYEABLE_LAMP);
        dropSelf(ModBlocks.LIGHTWORKS_TABLE);
    }
}