package com.rulo.intromod.datagen;

import com.rulo.intromod.IntroMod;
import com.rulo.intromod.registry.IntroItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class IntroItemModelProvider extends ItemModelProvider {
    public IntroItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, IntroMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(IntroItems.SALT.get());
    }
}
