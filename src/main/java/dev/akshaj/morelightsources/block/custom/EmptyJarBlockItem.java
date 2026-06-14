package dev.akshaj.morelightsources.block.custom;

import dev.akshaj.morelightsources.block.ModBlocks;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class EmptyJarBlockItem extends BlockItem {
    public EmptyJarBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getLevel().getBlockState(context.getClickedPos()).is(Blocks.FIREFLY_BUSH)) {
            if (!context.getLevel().isClientSide()) {
                context.getLevel().playSound(null, context.getClickedPos(), SoundEvents.BOTTLE_FILL_DRAGONBREATH, SoundSource.BLOCKS, 1.0F, 1.0F);
                context.getLevel().setBlock(context.getClickedPos(), Blocks.AIR.defaultBlockState(), 3);
                context.getItemInHand().shrink(1);
                ItemStack filledJar = ModBlocks.FIREFLY_JAR.asItem().getDefaultInstance();
                if (context.getPlayer() != null && !context.getPlayer().addItem(filledJar)) {
                    context.getPlayer().drop(filledJar, false);
                }
            }
            return InteractionResult.SUCCESS;
        }
        return super.useOn(context);
    }
}