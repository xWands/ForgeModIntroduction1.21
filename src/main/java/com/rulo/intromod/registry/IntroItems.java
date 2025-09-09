package com.rulo.intromod.registry;

import com.rulo.intromod.IntroMod;
import com.rulo.intromod.registry.items.MagnetSpikeItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class IntroItems {
    //レジストリの作成
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, IntroMod.MOD_ID);
    //アイテムの追加
    public static final RegistryObject<Item> SALT = ITEMS.register("salt",
            () -> new Item(new Item.Properties()));
    // IntroItems.java
    public static final RegistryObject<Item> MAGNET_SPIKE =
            ITEMS.register("magnet_spike_00", MagnetSpikeItem::new);





    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
