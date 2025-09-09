package com.rulo.intromod.registry.items;


import com.rulo.intromod.util.IBackWeapon;
import net.minecraft.world.item.SwordItem;

public class MagnetSpikeItem extends SwordItem implements IBackWeapon {
    private static final int BASE_DAMAGE = 8;
    private static final float ATTACK_SPEED = -2.8F;

    public MagnetSpikeItem() {
        super(ModTiers.MAGNET_SPIKE,
                new Properties()
                        .stacksTo(1)
                        .attributes(SwordItem.createAttributes(ModTiers.MAGNET_SPIKE, BASE_DAMAGE, ATTACK_SPEED))
        );
    }
}