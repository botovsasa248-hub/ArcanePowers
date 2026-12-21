package com.arcanepowers;

import com.arcanepowers.registry.ModItems;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ArcanePowers.MOD_ID)
public class ArcanePowers {

    public static final String MOD_ID = "arcane_powers";

    public ArcanePowers() {

        ModItems.ITEMS.register(
            FMLJavaModLoadingContext
                .get()
                .getModEventBus()
        );

        System.out.println("ARCANE POWERS LOADED!");
    }
}
