package com.qualizor.mod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class InfusionTableBlock extends Block {
    private static final VoxelShape SHAPE = Block.box(0, 0, 0, 16, 12, 16);

    public InfusionTableBlock(Properties properties) {
        super(properties);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos,
                                 Player player, InteractionHand hand, BlockHitResult hit) {
        if (!level.isClientSide()) {
            ItemStack heldItem = player.getItemInHand(hand);
            if (!heldItem.isEmpty()) {
                // Infusion mechanic: repair and slightly boost held item
                if (heldItem.isDamageableItem() && heldItem.isDamaged()) {
                    int repairAmount = Math.min(heldItem.getDamageValue(), heldItem.getMaxDamage() / 4);
                    heldItem.setDamageValue(heldItem.getDamageValue() - repairAmount);
                    level.playSound(null, pos, SoundEvents.ANVIL_USE, SoundSource.BLOCKS, 0.8F, 1.2F);
                    player.displayClientMessage(
                            Component.translatable("message.qualizor.infusion_success"), true);
                    return InteractionResult.SUCCESS;
                }
                player.displayClientMessage(
                        Component.translatable("message.qualizor.infusion_fail"), true);
            } else {
                player.displayClientMessage(
                        Component.translatable("message.qualizor.infusion_empty"), true);
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        double x = pos.getX() + 0.5;
        double y = pos.getY() + 0.8;
        double z = pos.getZ() + 0.5;

        if (random.nextInt(3) == 0) {
            level.addParticle(ParticleTypes.ENCHANT,
                    x + random.nextDouble() * 0.6 - 0.3,
                    y + random.nextDouble() * 0.4,
                    z + random.nextDouble() * 0.6 - 0.3,
                    0, 0.1, 0);
        }
        if (random.nextInt(5) == 0) {
            level.addParticle(ParticleTypes.END_ROD,
                    x, y + 0.5, z, 0, 0.05, 0);
        }
    }
}
