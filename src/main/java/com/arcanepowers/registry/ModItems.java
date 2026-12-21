package com.arcanepowers.registry;

import com.arcanepowers.ArcanePowers;
import com.arcanepowers.item.AwakeningBookItem;

import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(
            ForgeRegistries.ITEMS,
            ArcanePowers.MOD_ID
        );

    public static final RegistryObject<Item> AWAKENING_BOOK =
        ITEMS.register("awakening_book",
            () -> new AwakeningBookItem(
                new Item.Properties()
                    .group(ItemGroup.MISC)
                    .maxStackSize(1)
            )
        );
}
