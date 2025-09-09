package com.rulo.intromod.registry;

import com.rulo.intromod.IntroMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.awt.*;

public class IntroTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, IntroMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab>INTRO_TAB =
    TABS.register("intro_tab",() -> CreativeModeTab.builder()
            //タブのタイトル設定
            .title(Component.translatable("creativetabs.intro_tab"))
            //タブのアイコン設定
            .icon(IntroItems.SALT.get()::getDefaultInstance)
            //タブにアイテムの追加(必須)
            .displayItems((pParameters, pOutput) -> {
                pOutput.accept(IntroItems.SALT.get());
                pOutput.accept(IntroBlocks.SALT_BLOCK.get());
                pOutput.accept(IntroItems.MAGNET_SPIKE.get());
            })
            //検索バーの追加
            .withSearchBar()
            //タブの背景画像の追加
            .backgroundTexture(ResourceLocation.fromNamespaceAndPath(IntroMod.MOD_ID,"textures/gui/introtab_bg.png"))
            //ラベルカラーの設定
            .withLabelColor(Color.white.getRGB())
            //構築
            .build());

    public static void register(IEventBus eventBus) {
        TABS.register(eventBus);
    }




}
