package com.rulo.intromod.datagen;

import com.rulo.intromod.IntroMod;
import com.rulo.intromod.registry.IntroBlocks;
import com.rulo.intromod.registry.IntroItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

import java.util.Locale;

public class ENUSLanguageProvider extends LanguageProvider {
    public ENUSLanguageProvider(PackOutput output) {
        super(output, IntroMod.MOD_ID, Locale.US.toString().toLowerCase());
    }

    @Override
    protected void addTranslations() {
        addItem(IntroItems.SALT, "Salt");
        addItem(IntroItems.MAGNET_SPIKE, "Magnet_Spike_00");

        add("creativetabs.intro_tab", "Introduction");

        addBlock(IntroBlocks.SALT_BLOCK, "Salt Block");
    }
}