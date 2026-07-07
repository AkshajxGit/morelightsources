package dev.akshaj.morelightsources.datagen;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import dev.akshaj.morelightsources.block.ModBlocks;
import dev.akshaj.morelightsources.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registryLookup, RecipeOutput exporter) {
        return new RecipeProvider(registryLookup, exporter) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BRAZIER, 1)
                        .pattern(" i ")
                        .pattern("ici")
                        .pattern("sss")
                        .define('i', Items.IRON_INGOT)
                        .define('c', ItemTags.COALS)
                        .define('s', ItemTags.STONE_TOOL_MATERIALS)
                        .unlockedBy(getHasName(ModBlocks.BRAZIER), has(ModBlocks.BRAZIER))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SOUL_BRAZIER, 1)
                        .pattern(" i ")
                        .pattern("ici")
                        .pattern("sss")
                        .define('i', Items.IRON_INGOT)
                        .define('c', ItemTags.SOUL_FIRE_BASE_BLOCKS)
                        .define('s', ItemTags.STONE_TOOL_MATERIALS)
                        .unlockedBy(getHasName(ModBlocks.SOUL_BRAZIER), has(ModBlocks.SOUL_BRAZIER))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.COPPER_BRAZIER, 1)
                        .pattern(" i ")
                        .pattern("ici")
                        .pattern("sss")
                        .define('i', Items.IRON_INGOT)
                        .define('c', Items.COPPER_NUGGET)
                        .define('s', ItemTags.STONE_TOOL_MATERIALS)
                        .unlockedBy(getHasName(ModBlocks.COPPER_BRAZIER), has(ModBlocks.COPPER_BRAZIER))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.COPPER_CAMPFIRE, 1)
                        .pattern(" s ")
                        .pattern("scs")
                        .pattern("lll")
                        .define('s', Items.STICK)
                        .define('c', Items.COPPER_NUGGET)
                        .define('l', ItemTags.LOGS_THAT_BURN)
                        .unlockedBy(getHasName(ModBlocks.COPPER_CAMPFIRE), has(ModBlocks.COPPER_CAMPFIRE))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ENDER_BRAZIER, 1)
                        .pattern(" i ")
                        .pattern("ici")
                        .pattern("sss")
                        .define('i', Items.IRON_INGOT)
                        .define('c', Items.ENDER_PEARL)
                        .define('s', ItemTags.STONE_TOOL_MATERIALS)
                        .unlockedBy(getHasName(ModBlocks.ENDER_BRAZIER), has(ModBlocks.ENDER_BRAZIER))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.ENDER_CAMPFIRE, 1)
                        .pattern(" s ")
                        .pattern("scs")
                        .pattern("lll")
                        .define('s', Items.STICK)
                        .define('c', Items.ENDER_PEARL)
                        .define('l', ItemTags.LOGS_THAT_BURN)
                        .unlockedBy(getHasName(ModBlocks.ENDER_CAMPFIRE), has(ModBlocks.ENDER_CAMPFIRE))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.ENDER_TORCH, 4)
                        .pattern("c")
                        .pattern("s")
                        .define('c', Items.ENDER_PEARL)
                        .define('s', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.ENDER_TORCH), has(ModBlocks.ENDER_TORCH))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.ENDER_LANTERN, 1)
                        .pattern("iii")
                        .pattern("ici")
                        .pattern("iii")
                        .define('i', Items.IRON_NUGGET)
                        .define('c', ModBlocks.ENDER_TORCH)
                        .unlockedBy(getHasName(ModBlocks.ENDER_LANTERN), has(ModBlocks.ENDER_LANTERN))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.EMPTY_JAR, 3)
                        .pattern("g g")
                        .pattern(" g ")
                        .define('g', Items.GLASS)
                        .unlockedBy(getHasName(ModBlocks.EMPTY_JAR), has(ModBlocks.EMPTY_JAR))
                        .save(output);

                List<ItemLike> magnesiumSmeltables = List.of(
                        ModItems.RAW_MAGNESIUM,
                        ModBlocks.MAGNESIUM_ORE.asItem(),
                        ModBlocks.DEEPSLATE_MAGNESIUM_ORE.asItem()
                );

                oreSmelting(magnesiumSmeltables, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.MAGNESIUM_INGOT, 0.7f, 200, "magnesium");
                oreBlasting(magnesiumSmeltables, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.MAGNESIUM_INGOT, 0.7f, 100, "magnesium");

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGNESIUM_BLOCK, 1)
                        .pattern("###")
                        .pattern("###")
                        .pattern("###")
                        .define('#', ModItems.MAGNESIUM_INGOT)
                        .unlockedBy(getHasName(ModItems.MAGNESIUM_INGOT), has(ModItems.MAGNESIUM_INGOT))
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.MAGNESIUM_INGOT, 9)
                        .requires(ModBlocks.MAGNESIUM_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.MAGNESIUM_BLOCK), has(ModBlocks.MAGNESIUM_BLOCK))
                        .save(output, "morelightsources:magnesium_ingot_from_block");

                shaped(RecipeCategory.MISC, ModItems.MAGNESIUM_INGOT, 1)
                        .pattern("###")
                        .pattern("###")
                        .pattern("###")
                        .define('#', ModItems.MAGNESIUM_NUGGET)
                        .unlockedBy(getHasName(ModItems.MAGNESIUM_NUGGET), has(ModItems.MAGNESIUM_NUGGET))
                        .save(output, "morelightsources:magnesium_ingot_from_nuggets");

                shapeless(RecipeCategory.MISC, ModItems.MAGNESIUM_NUGGET, 9)
                        .requires(ModItems.MAGNESIUM_INGOT)
                        .unlockedBy(getHasName(ModItems.MAGNESIUM_INGOT), has(ModItems.MAGNESIUM_INGOT))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGNESITE_BLOCK, 1)
                        .pattern("##")
                        .pattern("##")
                        .define('#', ModItems.MAGNESITE_SHARD)
                        .unlockedBy(getHasName(ModItems.MAGNESITE_SHARD), has(ModItems.MAGNESITE_SHARD))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGNESITE_LIGHT_GLASS, 1)
                        .pattern(" s ")
                        .pattern("sgs")
                        .pattern(" s ")
                        .define('g', Items.GLASS)
                        .define('s', ModItems.MAGNESITE_SHARD)
                        .unlockedBy(getHasName(ModItems.MAGNESITE_SHARD), has(ModItems.MAGNESITE_SHARD))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGNESIUM_BRAZIER, 1)
                        .pattern(" i ")
                        .pattern("ici")
                        .pattern("sss")
                        .define('i', Items.IRON_INGOT)
                        .define('c', ModItems.MAGNESIUM_NUGGET)
                        .define('s', ItemTags.STONE_TOOL_MATERIALS)
                        .unlockedBy(getHasName(ModBlocks.MAGNESIUM_BRAZIER), has(ModBlocks.MAGNESIUM_BRAZIER))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.MAGNESIUM_CAMPFIRE, 1)
                        .pattern(" s ")
                        .pattern("scs")
                        .pattern("lll")
                        .define('s', Items.STICK)
                        .define('c', ModItems.MAGNESIUM_NUGGET)
                        .define('l', ItemTags.LOGS_THAT_BURN)
                        .unlockedBy(getHasName(ModBlocks.MAGNESIUM_CAMPFIRE), has(ModBlocks.MAGNESIUM_CAMPFIRE))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.MAGNESIUM_TORCH, 4)
                        .pattern("c")
                        .pattern("b")
                        .pattern("s")
                        .define('c', ModItems.MAGNESIUM_NUGGET)
                        .define('b', Items.COAL)
                        .define('s', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.MAGNESIUM_TORCH), has(ModBlocks.MAGNESIUM_TORCH))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.MAGNESIUM_LANTERN, 1)
                        .pattern("iii")
                        .pattern("ici")
                        .pattern("iii")
                        .define('i', Items.IRON_NUGGET)
                        .define('c', ModBlocks.MAGNESIUM_TORCH)
                        .unlockedBy(getHasName(ModBlocks.MAGNESIUM_LANTERN), has(ModBlocks.MAGNESIUM_LANTERN))
                        .save(output);

                shaped(RecipeCategory.TOOLS, ModItems.MAGNESITE_TUNER, 1)
                        .pattern("  M")
                        .pattern(" S ")
                        .pattern("S  ")
                        .define('M', ModItems.MAGNESITE_SHARD)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.MAGNESITE_SHARD), has(ModItems.MAGNESITE_SHARD))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.CANDLE_LANTERN, 1)
                        .pattern("iii")
                        .pattern("ici")
                        .pattern("iii")
                        .define('i', Items.IRON_NUGGET)
                        .define('c', Blocks.CANDLE)
                        .unlockedBy(getHasName(Blocks.CANDLE), has(Blocks.CANDLE))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.SPOOKY_LANTERN, 1)
                        .pattern("bbb")
                        .pattern("blb")
                        .pattern("bbb")
                        .define('b', Items.BONE)
                        .define('l', Blocks.LANTERN)
                        .unlockedBy(getHasName(Blocks.LANTERN), has(Blocks.LANTERN))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.CAT_LANTERN, 1)
                        .pattern("wwp")
                        .pattern("wlp")
                        .pattern("wpp")
                        .define('w', Blocks.WHITE_WOOL)
                        .define('p',Blocks.PINK_WOOL)
                        .define('l', Blocks.LANTERN)
                        .unlockedBy(getHasName(Blocks.LANTERN), has(Blocks.LANTERN))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.AUTUMN_LANTERN, 1)
                        .pattern("ccc")
                        .pattern("clp")
                        .pattern("ppp")
                        .define('c', Items.COPPER_NUGGET)
                        .define('p',    Items.COPPER_INGOT)
                        .define('l', Blocks.LANTERN)
                        .unlockedBy(getHasName(Blocks.LANTERN), has(Blocks.LANTERN))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.RED_CHINESE_LANTERN, 1)
                        .pattern("ggg")
                        .pattern("gdg")
                        .pattern("ggg")
                        .define('g', Items.GOLD_NUGGET)
                        .define('d', Items.RED_DYE)
                        .unlockedBy(getHasName(Items.GOLD_NUGGET), has(Items.GOLD_NUGGET))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.BLUE_CHINESE_LANTERN, 1)
                        .pattern("ggg")
                        .pattern("gdg")
                        .pattern("ggg")
                        .define('g', Items.GOLD_NUGGET)
                        .define('d', Items.BLUE_DYE)
                        .unlockedBy(getHasName(Items.GOLD_NUGGET), has(Items.GOLD_NUGGET))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.SAKURA_LANTERN, 1)
                        .pattern("ccc")
                        .pattern("clc")
                        .pattern("ccc")
                        .define('c', Blocks.CHERRY_LEAVES)
                        .define('l', Blocks.LANTERN)
                        .unlockedBy(getHasName(Blocks.LANTERN), has(Blocks.LANTERN))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.HURRICANE_LANTERN, 1)
                        .pattern(" i ")
                        .pattern("ili")
                        .pattern(" i ")
                        .define('i', Items.IRON_NUGGET)
                        .define('l', Blocks.LANTERN)
                        .unlockedBy(getHasName(Blocks.LANTERN), has(Blocks.LANTERN))
                        .save(output);

                shaped(RecipeCategory.REDSTONE, ModBlocks.DYEABLE_LAMP, 1)
                        .pattern(" i ")
                        .pattern("iti")
                        .pattern(" i ")
                        .define('i', Ingredient.of(Items.AMETHYST_SHARD, Items.PRISMARINE_SHARD, ModItems.MAGNESITE_SHARD))
                        .define('t', Ingredient.of(Blocks.TORCH, Blocks.SOUL_TORCH, Blocks.COPPER_TORCH, Blocks.REDSTONE_TORCH, ModBlocks.ENDER_TORCH, ModBlocks.MAGNESIUM_TORCH))
                        .unlockedBy(getHasName(ModBlocks.DYEABLE_LAMP), has(ModBlocks.DYEABLE_LAMP))
                        .save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "ModRecipeProvider";
    }
}