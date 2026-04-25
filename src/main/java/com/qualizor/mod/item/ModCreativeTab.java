package com.qualizor.mod.item;

import com.qualizor.mod.QualizorMod;
import com.qualizor.mod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, QualizorMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> QUALIZOR_TAB = CREATIVE_MODE_TABS.register("qualizor_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.QUALIZOR_INGOT.get()))
                    .title(Component.translatable("creativetab.qualizor_tab"))
                    .displayItems((parameters, output) -> {
                        // Materials
                        output.accept(ModItems.QUALIZOR_INGOT.get());
                        output.accept(ModItems.RAW_QUALIZOR.get());
                        output.accept(ModItems.QUALIZOR_NUGGET.get());
                        output.accept(ModItems.DARKIUM_INGOT.get());
                        output.accept(ModItems.RAW_DARKIUM.get());
                        output.accept(ModItems.DARKIUM_NUGGET.get());

                        // Qualizor Tools
                        output.accept(ModItems.QUALIZOR_SWORD.get());
                        output.accept(ModItems.QUALIZOR_PICKAXE.get());
                        output.accept(ModItems.QUALIZOR_AXE.get());
                        output.accept(ModItems.QUALIZOR_SHOVEL.get());
                        output.accept(ModItems.QUALIZOR_HOE.get());

                        // Darkium Tools
                        output.accept(ModItems.DARKIUM_SWORD.get());
                        output.accept(ModItems.DARKIUM_PICKAXE.get());
                        output.accept(ModItems.DARKIUM_AXE.get());
                        output.accept(ModItems.DARKIUM_SHOVEL.get());
                        output.accept(ModItems.DARKIUM_HOE.get());

                        // Qualizor Armor
                        output.accept(ModItems.QUALIZOR_HELMET.get());
                        output.accept(ModItems.QUALIZOR_CHESTPLATE.get());
                        output.accept(ModItems.QUALIZOR_LEGGINGS.get());
                        output.accept(ModItems.QUALIZOR_BOOTS.get());

                        // Darkium Armor
                        output.accept(ModItems.DARKIUM_HELMET.get());
                        output.accept(ModItems.DARKIUM_CHESTPLATE.get());
                        output.accept(ModItems.DARKIUM_LEGGINGS.get());
                        output.accept(ModItems.DARKIUM_BOOTS.get());

                        // Blocks
                        output.accept(ModBlocks.QUALIZOR_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_QUALIZOR_ORE.get());
                        output.accept(ModBlocks.DARKIUM_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_DARKIUM_ORE.get());
                        output.accept(ModBlocks.QUALIZOR_BLOCK.get());
                        output.accept(ModBlocks.DARKIUM_BLOCK.get());
                        output.accept(ModBlocks.RAW_QUALIZOR_BLOCK.get());
                        output.accept(ModBlocks.RAW_DARKIUM_BLOCK.get());
                        output.accept(ModBlocks.QUALIZOR_LAMP.get());
                        output.accept(ModBlocks.DARKIUM_LAMP.get());
                        output.accept(ModBlocks.QUALIZOR_PILLAR.get());
                        output.accept(ModBlocks.QUALIZOR_BRICKS.get());
                        output.accept(ModBlocks.DARKIUM_BRICKS.get());
                        output.accept(ModBlocks.INFUSION_TABLE.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
