package com.qualizor.mod.block;

import com.qualizor.mod.QualizorMod;
import com.qualizor.mod.item.ModItems;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, QualizorMod.MOD_ID);

    // Ores
    public static final RegistryObject<Block> QUALIZOR_ORE = registerBlock("qualizor_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(Blocks.DIAMOND_ORE)
                    .strength(4.0F, 3.0F).requiresCorrectToolForDrops(), UniformInt.of(3, 7)));

    public static final RegistryObject<Block> DEEPSLATE_QUALIZOR_ORE = registerBlock("deepslate_qualizor_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE_DIAMOND_ORE)
                    .strength(5.5F, 3.0F).requiresCorrectToolForDrops(), UniformInt.of(3, 7)));

    public static final RegistryObject<Block> DARKIUM_ORE = registerBlock("darkium_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(Blocks.ANCIENT_DEBRIS)
                    .strength(6.0F, 6.0F).requiresCorrectToolForDrops(), UniformInt.of(5, 10)));

    public static final RegistryObject<Block> DEEPSLATE_DARKIUM_ORE = registerBlock("deepslate_darkium_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(Blocks.ANCIENT_DEBRIS)
                    .strength(7.0F, 6.0F).requiresCorrectToolForDrops(), UniformInt.of(5, 10)));

    // Storage Blocks
    public static final RegistryObject<Block> QUALIZOR_BLOCK = registerBlock("qualizor_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.DIAMOND_BLOCK)
                    .strength(5.0F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final RegistryObject<Block> DARKIUM_BLOCK = registerBlock("darkium_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK)
                    .strength(7.0F, 8.0F).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK)));

    public static final RegistryObject<Block> RAW_QUALIZOR_BLOCK = registerBlock("raw_qualizor_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.RAW_IRON_BLOCK)
                    .strength(4.0F, 5.0F).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> RAW_DARKIUM_BLOCK = registerBlock("raw_darkium_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.RAW_IRON_BLOCK)
                    .strength(5.0F, 6.0F).requiresCorrectToolForDrops()));

    // Decorative Blocks
    public static final RegistryObject<Block> QUALIZOR_LAMP = registerBlock("qualizor_lamp",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GLOWSTONE)
                    .strength(1.5F).lightLevel(state -> 15).sound(SoundType.GLASS)));

    public static final RegistryObject<Block> DARKIUM_LAMP = registerBlock("darkium_lamp",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GLOWSTONE)
                    .strength(2.0F).lightLevel(state -> 12).sound(SoundType.GLASS)));

    public static final RegistryObject<Block> QUALIZOR_PILLAR = registerBlock("qualizor_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.QUARTZ_PILLAR)
                    .strength(3.0F, 4.0F).sound(SoundType.STONE)));

    public static final RegistryObject<Block> QUALIZOR_BRICKS = registerBlock("qualizor_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS)
                    .strength(3.0F, 6.0F).sound(SoundType.STONE)));

    public static final RegistryObject<Block> DARKIUM_BRICKS = registerBlock("darkium_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS)
                    .strength(4.0F, 8.0F).sound(SoundType.DEEPSLATE_BRICKS)));

    // Functional Blocks
    public static final RegistryObject<Block> INFUSION_TABLE = registerBlock("infusion_table",
            () -> new InfusionTableBlock(BlockBehaviour.Properties.copy(Blocks.ENCHANTING_TABLE)
                    .strength(5.0F, 1200.0F).lightLevel(state -> 7)));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
