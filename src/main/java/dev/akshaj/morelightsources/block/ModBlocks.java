package dev.akshaj.morelightsources.block;

import dev.akshaj.morelightsources.MoreLightSources;
import dev.akshaj.morelightsources.block.custom.*;
import dev.akshaj.morelightsources.fluid.ModFluids;
import dev.akshaj.morelightsources.particle.ModParticles;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

@SuppressWarnings({"unused", "SameParameterValue"})
public class ModBlocks {

    public static final Block BRAZIER = register("brazier",
            properties -> new BrazierBlock(properties
                    .mapColor(MapColor.STONE)
                    .noOcclusion()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.STONE)
                    .lightLevel(state -> state.getValue(BrazierBlock.LIT) ? 15 : 0)
            )
    );

    public static final Block SOUL_BRAZIER = register("soul_brazier",
            properties -> new BrazierBlock(properties
                    .mapColor(MapColor.STONE)
                    .noOcclusion()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.STONE)
                    .lightLevel(state -> state.getValue(BrazierBlock.LIT) ? 15 : 0)
            )
    );

    public static final Block COPPER_BRAZIER = register("copper_brazier",
            properties -> new BrazierBlock(properties
                    .mapColor(MapColor.STONE)
                    .noOcclusion()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.STONE)
                    .lightLevel(state -> state.getValue(BrazierBlock.LIT) ? 15 : 0)
            )
    );

    public static final Block MAGNESIUM_BRAZIER = register("magnesium_brazier",
            properties -> new BrazierBlock(properties
                    .mapColor(MapColor.STONE)
                    .noOcclusion()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.STONE)
                    .lightLevel(state -> state.getValue(BrazierBlock.LIT) ? 15 : 0)
            )
    );

    public static final Block ENDER_BRAZIER = register("ender_brazier",
            properties -> new BrazierBlock(properties
                    .mapColor(MapColor.STONE)
                    .noOcclusion()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.STONE)
                    .lightLevel(state -> state.getValue(BrazierBlock.LIT) ? 15 : 0)
            )
    );


    public static final Block COPPER_CAMPFIRE = register("copper_campfire",
            properties -> new CampfireBlock(true, 1, properties
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .strength(2.0f, 2.0f)
                    .sound(SoundType.WOOD)
                    .lightLevel(state -> (Boolean) state.getValue(CampfireBlock.LIT) ? 14 : 0)
                    .noOcclusion()
                    .ignitedByLava()
            )
    );

    public static final Block ENDER_CAMPFIRE = register("ender_campfire",
            properties -> new CampfireBlock(true, 1, properties
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(2.0f, 2.0f)
                    .sound(SoundType.WOOD)
                    .lightLevel(state -> (Boolean) state.getValue(CampfireBlock.LIT) ? 14 : 0)
                    .noOcclusion()
                    .ignitedByLava()
            )
    );

    public static final Block MAGNESIUM_CAMPFIRE = register("magnesium_campfire",
            properties -> new CampfireBlock(true, 1, properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(2.0f, 2.0f)
                    .sound(SoundType.WOOD)
                    .lightLevel(state -> (Boolean) state.getValue(CampfireBlock.LIT) ? 14 : 0)
                    .noOcclusion()
                    .ignitedByLava()
            )
    );

    public static final Block COPPER_FIRE = registerBlockWithoutBlockItem("copper_fire",
            properties -> new CopperFireBlock(properties
                    .mapColor(MapColor.COLOR_LIGHT_GREEN)
                    .replaceable()
                    .noCollision()
                    .instabreak()
                    .lightLevel((statex) -> 14)
                    .sound(SoundType.WOOL)
                    .pushReaction(PushReaction.DESTROY)
            )
    );

    public static final Block EMPTY_JAR = registerJar("empty_jar",
            properties -> new FireflyJarBlock(properties
                    .mapColor(MapColor.NONE)
                    .noOcclusion()
                    .sound(SoundType.GLASS)
                    .strength(0.3f)
            )
    );

    public static final Block FIREFLY_JAR = register("firefly_jar",
            properties -> new FireflyJarBlock(properties
                    .mapColor(MapColor.NONE)
                    .noOcclusion()
                    .sound(SoundType.GLASS)
                    .strength(0.3f)
                    .lightLevel(state -> 12)
                    .emissiveRendering((state, level, pos) -> true)
            )
    );

    public static final Block ENDER_FIRE = registerBlockWithoutBlockItem("ender_fire",
            properties -> new EnderFireBlock(properties
                    .mapColor(MapColor.COLOR_PURPLE)
                    .replaceable()
                    .noCollision()
                    .instabreak()
                    .lightLevel((statex) -> 12)
                    .sound(SoundType.WOOL)
                    .pushReaction(PushReaction.DESTROY)
            )
    );

    public static final Block ENDER_LANTERN = register("ender_lantern",
            properties -> new LanternBlock(properties
                    .mapColor(MapColor.COLOR_PURPLE)
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .strength(3.5f)
                    .lightLevel(state -> 12)
            )
    );

    public static final Block ENDER_TORCH = registerBlockWithoutBlockItem("ender_torch",
            properties -> new TorchBlock(ModParticles.ENDER_FIRE_FLAME, properties
                    .mapColor(MapColor.COLOR_PURPLE)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 12)
                    .sound(SoundType.WOOD)
            )
    );

    public static final Block ENDER_WALL_TORCH = registerBlockWithoutBlockItem("ender_wall_torch",
            properties -> new WallTorchBlock(ModParticles.ENDER_FIRE_FLAME, properties
                    .mapColor(MapColor.COLOR_PURPLE)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 12)
                    .sound(SoundType.WOOD)
            )
    );

    public static final Block MAGNESIUM_ORE = register("magnesium_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
                    .strength(3.0f, 3.0f)
            )
    );

    public static final Block DEEPSLATE_MAGNESIUM_ORE = register("deepslate_magnesium_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
                    .strength(4.5f, 3.0f)
            )
    );

    public static final Block MAGNESIUM_BLOCK = register("magnesium_block",
            properties -> new Block(properties
                    .strength(5.0f, 6.0f)
            )
    );

    public static final Block MAGNESIUM_FIRE = registerBlockWithoutBlockItem("magnesium_fire",
            properties -> new MagnesiumFireBlock(properties
                    .mapColor(MapColor.COLOR_PURPLE)
                    .replaceable()
                    .noCollision()
                    .instabreak()
                    .lightLevel((statex) -> 15)
                    .sound(SoundType.WOOL)
                    .pushReaction(PushReaction.DESTROY)
            )
    );

    public static final Block PERIDOTITE = register("peridotite",
            properties -> new Block(BlockBehaviour.Properties
                    .ofFullCopy(Blocks.SMOOTH_BASALT)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "peridotite")))
            )
    );

    public static final Block DOLOMITE = register("dolomite",
            properties -> new Block(BlockBehaviour.Properties
                    .ofFullCopy(Blocks.CALCITE)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "dolomite")))
            )
    );

    public static final Block MAGNESITE_BLOCK = register("magnesite_block",
            properties -> new MagnesiteBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(1.5f)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
            )
    );

    public static final Block BUDDING_MAGNESITE = register("budding_magnesite",
            properties -> new BuddingMagnesiteBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .randomTicks()
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.DESTROY)
            )
    );

    public static final Block MAGNESITE_CLUSTER = register("magnesite_cluster",
            properties -> new MagnesiteClusterBlock(7.0f, 10.0f, properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .forceSolidOn()
                    .noOcclusion()
                    .sound(SoundType.AMETHYST_CLUSTER)
                    .strength(1.5F)
                    .lightLevel((statex) -> 5)
                    .pushReaction(PushReaction.DESTROY)
            )
    );

    public static final Block SMALL_MAGNESITE_BUD = register("small_magnesite_bud",
            properties -> new MagnesiteClusterBlock(5.0f, 10.0f, BlockBehaviour.Properties
                    .ofFullCopy(ModBlocks.MAGNESITE_CLUSTER)
                    .sound(SoundType.SMALL_AMETHYST_BUD)
                    .lightLevel((statex) -> 1)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "small_magnesite_bud")))
            )
    );

    public static final Block MEDIUM_MAGNESITE_BUD = register("medium_magnesite_bud",
            properties -> new MagnesiteClusterBlock(4.0f, 10.0f, BlockBehaviour.Properties
                    .ofFullCopy(ModBlocks.MAGNESITE_CLUSTER)
                    .sound(SoundType.MEDIUM_AMETHYST_BUD)
                    .lightLevel((statex) -> 2)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "medium_magnesite_bud")))
            )
    );

    public static final Block LARGE_MAGNESITE_BUD = register("large_magnesite_bud",
            properties -> new MagnesiteClusterBlock(3.0f, 8.0f, BlockBehaviour.Properties
                    .ofFullCopy(ModBlocks.MAGNESITE_CLUSTER)
                    .sound(SoundType.LARGE_AMETHYST_BUD)
                    .lightLevel((statex) -> 4)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, "large_magnesite_bud")))
            )
    );

    public static final Block MAGNESIUM_LANTERN = register("magnesium_lantern",
            properties -> new LanternBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .strength(3.5f)
                    .lightLevel(state -> 15)
            )
    );

    public static final Block MAGNESIUM_TORCH = registerBlockWithoutBlockItem("magnesium_torch",
            properties -> new TorchBlock(ModParticles.MAGNESIUM_FIRE_FLAME, properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 15)
                    .sound(SoundType.WOOD)
            )
    );

    public static final Block MAGNESIUM_WALL_TORCH = registerBlockWithoutBlockItem("magnesium_wall_torch",
            properties -> new WallTorchBlock(ModParticles.MAGNESIUM_FIRE_FLAME, properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 15)
                    .sound(SoundType.WOOD)
            )
    );

    public static final Block MAGNESITE_LIGHT_GLASS = register("magnesite_light_glass",
            properties -> new MagnesiteLightBlock(properties
                    .strength(0.3f)
                    .sound(SoundType.GLASS)
                    .lightLevel(state -> state.getValue(MagnesiteLightBlock.LEVEL))
                    .noOcclusion()
                    .isValidSpawn((state, getter, pos, entityType) -> false)
            )
    );


    public static final Block CANDLE_LANTERN = register("candle_lantern",
            properties -> new LanternBlock(properties
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .strength(3.5f)
                    .lightLevel(state -> 15)
            )
    );

    public static final Block SPOOKY_LANTERN = register("spooky_lantern",
            properties -> new LanternBlock(properties
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .strength(3.5f)
                    .lightLevel(state -> 15)
            )
    );

    public static final Block CAT_LANTERN = register("cat_lantern",
            properties -> new LanternBlock(properties
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .strength(3.5f)
                    .lightLevel(state -> 15)
            )
    );

    public static final Block AUTUMN_LANTERN = register("autumn_lantern",
            properties -> new LanternBlock(properties
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .strength(3.5f)
                    .lightLevel(state -> 15)
            )
    );

    public static final Block RED_CHINESE_LANTERN = register("red_chinese_lantern",
            properties -> new LanternBlock(properties
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .strength(3.5f)
                    .lightLevel(state -> 15)
            )
    );

    public static final Block BLUE_CHINESE_LANTERN = register("blue_chinese_lantern",
            properties -> new LanternBlock(properties
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .strength(3.5f)
                    .lightLevel(state -> 15)
            )
    );

    public static final Block SAKURA_LANTERN = register("sakura_lantern",
            properties -> new LanternBlock(properties
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .strength(3.5f)
                    .lightLevel(state -> 15)
            )
    );

    public static final Block HURRICANE_LANTERN = register("hurricane_lantern",
            properties -> new LanternBlock(properties
                    .noOcclusion()
                    .sound(SoundType.LANTERN)
                    .strength(3.5f)
                    .lightLevel(state -> 15)
            )
    );

    public static final Block LISTENING_LAMP = register("listening_lamp",
            properties -> new ListeningLampBlock(properties
                    .strength(3.5f)
                    .sound(SoundType.GLASS)
                    .lightLevel(state -> state.getValue(ListeningLampBlock.LIT) ? 15 : 0)
            )
    );

    public static final Block WOLF_STATUE = register("wolf_statue",
            properties -> new Block(properties
                    .lightLevel(statex -> 12)
                    .sound(SoundType.STONE)
            )
    );

    public static final Block VILLAGER_STATUE = register("villager_statue",
            properties -> new Block(properties
                    .lightLevel(statex -> 12)
                    .sound(SoundType.STONE)
            )
    );

    public static final Block HORSE_STATUE = register("horse_statue",
            properties -> new Block(properties
                    .lightLevel(statex -> 12)
                    .sound(SoundType.STONE)
            )
    );

    public static final Block SCONCE = registerBlockWithoutBlockItem("sconce",
            properties -> new TorchBlock(ParticleTypes.FLAME, properties
                    .mapColor(MapColor.WOOD)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 15)
                    .sound(SoundType.IRON)
            )
    );

    public static final Block WALL_SCONCE = registerBlockWithoutBlockItem("wall_sconce",
            properties -> new WallTorchBlock(ParticleTypes.FLAME, properties
                    .mapColor(MapColor.WOOD)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 15)
                    .sound(SoundType.IRON)
            )
    );

    public static final Block SOUL_SCONCE = registerBlockWithoutBlockItem("soul_sconce",
            properties -> new TorchBlock(ParticleTypes.SOUL_FIRE_FLAME, properties
                    .mapColor(MapColor.WOOD)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 15)
                    .sound(SoundType.IRON)
            )
    );

    public static final Block SOUL_WALL_SCONCE = registerBlockWithoutBlockItem("soul_wall_sconce",
            properties -> new WallTorchBlock(ParticleTypes.SOUL_FIRE_FLAME, properties
                    .mapColor(MapColor.WOOD)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 15)
                    .sound(SoundType.IRON)
            )
    );

    public static final Block COPPER_SCONCE = registerBlockWithoutBlockItem("copper_sconce",
            properties -> new TorchBlock(ParticleTypes.COPPER_FIRE_FLAME, properties
                    .mapColor(MapColor.WOOD)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 15)
                    .sound(SoundType.IRON)
            )
    );

    public static final Block COPPER_WALL_SCONCE = registerBlockWithoutBlockItem("copper_wall_sconce",
            properties -> new WallTorchBlock(ParticleTypes.COPPER_FIRE_FLAME, properties
                    .mapColor(MapColor.WOOD)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 15)
                    .sound(SoundType.IRON)
            )
    );

    public static final Block ENDER_SCONCE = registerBlockWithoutBlockItem("ender_sconce",
            properties -> new TorchBlock(ModParticles.ENDER_FIRE_FLAME, properties
                    .mapColor(MapColor.WOOD)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 15)
                    .sound(SoundType.IRON)
            )
    );

    public static final Block ENDER_WALL_SCONCE = registerBlockWithoutBlockItem("ender_wall_sconce",
            properties -> new WallTorchBlock(ModParticles.ENDER_FIRE_FLAME, properties
                    .mapColor(MapColor.WOOD)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 15)
                    .sound(SoundType.IRON)
            )
    );

    public static final Block MAGNESIUM_SCONCE = registerBlockWithoutBlockItem("magnesium_sconce",
            properties -> new TorchBlock(ModParticles.MAGNESIUM_FIRE_FLAME, properties
                    .mapColor(MapColor.WOOD)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 15)
                    .sound(SoundType.IRON)
            )
    );

    public static final Block MAGNESIUM_WALL_SCONCE = registerBlockWithoutBlockItem("magnesium_wall_sconce",
            properties -> new WallTorchBlock(ModParticles.MAGNESIUM_FIRE_FLAME, properties
                    .mapColor(MapColor.WOOD)
                    .noCollision()
                    .instabreak()
                    .lightLevel(state -> 15)
                    .sound(SoundType.IRON)
            )
    );

    public static final Block RESONANCE = registerBlockWithoutBlockItem("resonance_block",
            properties -> new LiquidBlock(ModFluids.RESONANCE, properties
                    .mapColor(MapColor.COLOR_CYAN)
                    .replaceable()
                    .noCollision()
                    .randomTicks()
                    .strength(100.0F)
                    .lightLevel((statex) -> 15)
                    .pushReaction(PushReaction.DESTROY)
                    .noLootTable()
                    .liquid()
                    .sound(SoundType.EMPTY)
            )
    );

    public static final Block DYEABLE_LAMP = register("dyeable_lamp",
            properties -> new DyeableLampBlock(properties
                    .strength(3.5f)
                    .sound(SoundType.GLASS)
                    .lightLevel(state -> state.getValue(DyeableLampBlock.LIT) ? 15 : 0)
            )
    );

    public static final Block LIGHTWORKS_TABLE = register("lightworks_table",
            properties -> new Block(properties
                    .sound(SoundType.GLASS)
            )
    );

    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name), function.apply(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name)))));
    }

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name), toRegister);
    }

    private static Block registerJar(String name, Function<BlockBehaviour.Properties, Block> blockFactory) {
        Block block = blockFactory.apply(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name))));
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name),
                new EmptyJarBlockItem(block, new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name)))));
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name), block);
    }

    private static void registerTorchItem(String name, Block standingBlock, Block wallBlock) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name),
                new StandingAndWallBlockItem(standingBlock, wallBlock, net.minecraft.core.Direction.DOWN, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name)))));
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MoreLightSources.MOD_ID, name)))));
    }

    public static void registerModBlocks() {
        MoreLightSources.LOGGER.info("Registering Blocks for More Light Sources");
        registerTorchItem("ender_torch", ENDER_TORCH, ENDER_WALL_TORCH);
        registerTorchItem("magnesium_torch", MAGNESIUM_TORCH, MAGNESIUM_WALL_TORCH);
        registerTorchItem("sconce", SCONCE, WALL_SCONCE);
        registerTorchItem("soul_sconce", SOUL_SCONCE, SOUL_WALL_SCONCE);
        registerTorchItem("copper_sconce", COPPER_SCONCE, COPPER_WALL_SCONCE);
        registerTorchItem("ender_sconce", ENDER_SCONCE, ENDER_WALL_SCONCE);
        registerTorchItem("magnesium_sconce", MAGNESIUM_SCONCE, MAGNESIUM_WALL_SCONCE);
    }
}