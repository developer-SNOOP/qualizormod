package com.qualizor.mod.event;

import com.qualizor.mod.QualizorMod;
import com.qualizor.mod.item.ModArmorMaterials;
import com.qualizor.mod.item.ModItems;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(modid = QualizorMod.MOD_ID)
public class ModEvents {

    /**
     * Full Qualizor armor set grants: Speed I, Haste I
     * Full Darkium armor set grants: Resistance I, Night Vision, Fire Resistance
     */
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (player.level().isClientSide()) return;

        if (hasFullArmorSet(player, ModArmorMaterials.QUALIZOR)) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, false, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 40, 0, false, false, true));
        }

        if (hasFullArmorSet(player, ModArmorMaterials.DARKIUM)) {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, false, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 220, 0, false, false, true));
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, false, false, true));

            // Magnet mechanic: attract nearby items when wearing full Darkium
            magnetEffect(player);
        }
    }

    /**
     * Darkium sword applies Wither effect on hit
     */
    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        if (event.getSource().getEntity() instanceof Player player) {
            ItemStack weapon = player.getMainHandItem();
            if (weapon.is(ModItems.DARKIUM_SWORD.get())) {
                event.getEntity().addEffect(
                        new MobEffectInstance(MobEffects.WITHER, 100, 1));
            }
            if (weapon.is(ModItems.QUALIZOR_SWORD.get())) {
                event.getEntity().addEffect(
                        new MobEffectInstance(MobEffects.GLOWING, 200, 0));
            }
        }
    }

    private static boolean hasFullArmorSet(Player player, ModArmorMaterials material) {
        for (ItemStack stack : player.getArmorSlots()) {
            if (stack.isEmpty() || !(stack.getItem() instanceof ArmorItem armorItem)) {
                return false;
            }
            if (armorItem.getMaterial() != material) {
                return false;
            }
        }
        return true;
    }

    private static void magnetEffect(Player player) {
        double range = 8.0;
        AABB area = player.getBoundingBox().inflate(range);
        List<ItemEntity> items = player.level().getEntitiesOfClass(ItemEntity.class, area);

        for (ItemEntity itemEntity : items) {
            if (itemEntity.isAlive() && !itemEntity.hasPickUpDelay()) {
                Vec3 direction = player.position().subtract(itemEntity.position()).normalize().scale(0.15);
                itemEntity.setDeltaMovement(itemEntity.getDeltaMovement().add(direction));
            }
        }
    }
}
