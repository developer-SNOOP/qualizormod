package com.qualizor.mod.item;

import com.qualizor.mod.QualizorMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.TierSortingRegistry;

import java.util.List;

public class ModToolTiers {
    public static final Tier QUALIZOR = TierSortingRegistry.registerTier(
            new ForgeTier(
                    4,    // harvest level (above diamond)
                    2200, // durability
                    9.5F, // speed
                    3.5F, // attack damage bonus
                    18,   // enchantability
                    null, // tag
                    () -> Ingredient.of(ModItems.QUALIZOR_INGOT.get())
            ),
            new ResourceLocation(QualizorMod.MOD_ID, "qualizor"),
            List.of(Tiers.DIAMOND),
            List.of(Tiers.NETHERITE)
    );

    public static final Tier DARKIUM = TierSortingRegistry.registerTier(
            new ForgeTier(
                    5,    // harvest level (above netherite)
                    3200, // durability
                    11.0F,// speed
                    4.5F, // attack damage bonus
                    22,   // enchantability
                    null, // tag
                    () -> Ingredient.of(ModItems.DARKIUM_INGOT.get())
            ),
            new ResourceLocation(QualizorMod.MOD_ID, "darkium"),
            List.of(Tiers.NETHERITE),
            List.of()
    );
}
