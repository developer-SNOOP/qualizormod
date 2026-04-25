package com.qualizor.mod.item;

import com.qualizor.mod.QualizorMod;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, QualizorMod.MOD_ID);

    // Raw materials
    public static final RegistryObject<Item> QUALIZOR_INGOT = ITEMS.register("qualizor_ingot",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_QUALIZOR = ITEMS.register("raw_qualizor",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DARKIUM_INGOT = ITEMS.register("darkium_ingot",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_DARKIUM = ITEMS.register("raw_darkium",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> QUALIZOR_NUGGET = ITEMS.register("qualizor_nugget",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DARKIUM_NUGGET = ITEMS.register("darkium_nugget",
            () -> new Item(new Item.Properties()));

    // Qualizor Tools
    public static final RegistryObject<Item> QUALIZOR_SWORD = ITEMS.register("qualizor_sword",
            () -> new SwordItem(ModToolTiers.QUALIZOR, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<Item> QUALIZOR_PICKAXE = ITEMS.register("qualizor_pickaxe",
            () -> new PickaxeItem(ModToolTiers.QUALIZOR, 1, -2.8F, new Item.Properties()));
    public static final RegistryObject<Item> QUALIZOR_AXE = ITEMS.register("qualizor_axe",
            () -> new AxeItem(ModToolTiers.QUALIZOR, 5.0F, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> QUALIZOR_SHOVEL = ITEMS.register("qualizor_shovel",
            () -> new ShovelItem(ModToolTiers.QUALIZOR, 1.5F, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> QUALIZOR_HOE = ITEMS.register("qualizor_hoe",
            () -> new HoeItem(ModToolTiers.QUALIZOR, -3, 0.0F, new Item.Properties()));

    // Darkium Tools
    public static final RegistryObject<Item> DARKIUM_SWORD = ITEMS.register("darkium_sword",
            () -> new SwordItem(ModToolTiers.DARKIUM, 4, -2.4F, new Item.Properties()));
    public static final RegistryObject<Item> DARKIUM_PICKAXE = ITEMS.register("darkium_pickaxe",
            () -> new PickaxeItem(ModToolTiers.DARKIUM, 1, -2.8F, new Item.Properties()));
    public static final RegistryObject<Item> DARKIUM_AXE = ITEMS.register("darkium_axe",
            () -> new AxeItem(ModToolTiers.DARKIUM, 6.0F, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> DARKIUM_SHOVEL = ITEMS.register("darkium_shovel",
            () -> new ShovelItem(ModToolTiers.DARKIUM, 1.5F, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> DARKIUM_HOE = ITEMS.register("darkium_hoe",
            () -> new HoeItem(ModToolTiers.DARKIUM, -4, 0.0F, new Item.Properties()));

    // Qualizor Armor
    public static final RegistryObject<Item> QUALIZOR_HELMET = ITEMS.register("qualizor_helmet",
            () -> new ArmorItem(ModArmorMaterials.QUALIZOR, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> QUALIZOR_CHESTPLATE = ITEMS.register("qualizor_chestplate",
            () -> new ArmorItem(ModArmorMaterials.QUALIZOR, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> QUALIZOR_LEGGINGS = ITEMS.register("qualizor_leggings",
            () -> new ArmorItem(ModArmorMaterials.QUALIZOR, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> QUALIZOR_BOOTS = ITEMS.register("qualizor_boots",
            () -> new ArmorItem(ModArmorMaterials.QUALIZOR, ArmorItem.Type.BOOTS, new Item.Properties()));

    // Darkium Armor
    public static final RegistryObject<Item> DARKIUM_HELMET = ITEMS.register("darkium_helmet",
            () -> new ArmorItem(ModArmorMaterials.DARKIUM, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> DARKIUM_CHESTPLATE = ITEMS.register("darkium_chestplate",
            () -> new ArmorItem(ModArmorMaterials.DARKIUM, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> DARKIUM_LEGGINGS = ITEMS.register("darkium_leggings",
            () -> new ArmorItem(ModArmorMaterials.DARKIUM, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> DARKIUM_BOOTS = ITEMS.register("darkium_boots",
            () -> new ArmorItem(ModArmorMaterials.DARKIUM, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
