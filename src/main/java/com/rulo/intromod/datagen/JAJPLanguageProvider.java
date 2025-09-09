package com.rulo.intromod.datagen;

import com.rulo.intromod.IntroMod;
import com.rulo.intromod.registry.IntroBlocks;
import com.rulo.intromod.registry.IntroItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

import java.util.Locale;

public class JAJPLanguageProvider extends LanguageProvider {
    public JAJPLanguageProvider(PackOutput output) {
        super(output, IntroMod.MOD_ID, Locale.JAPAN.toString().toLowerCase());
    }

    @Override
    protected void addTranslations() {
        addItem(IntroItems.SALT, "塩");
        addItem(IntroItems.MAGNET_SPIKE, "マグネットスパイク_00");

        add("creativetabs.intro_tab", "入門");

        addBlock(IntroBlocks.SALT_BLOCK, "塩ブロック");
    }
}