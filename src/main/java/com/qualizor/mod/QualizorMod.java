package com.qualizor.mod;

import com.qualizor.mod.block.ModBlocks;
import com.qualizor.mod.item.ModCreativeTab;
import com.qualizor.mod.item.ModItems;
import com.qualizor.mod.world.ModOreGeneration;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(QualizorMod.MOD_ID)
public class QualizorMod {
    public static final String MOD_ID = "qualizor";

    public QualizorMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModCreativeTab.register(modEventBus);
        ModOreGeneration.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
    }
}
