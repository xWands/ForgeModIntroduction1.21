package com.rulo.intromod.util;


import net.minecraft.world.entity.player.Player;

public interface IBackWeapon {
    // 背中に表示するかどうか（デフォルトは「攻撃中/使用中でなければ表示」）
    default boolean shouldShowOnBack(Player player) {
        return !player.swinging && !player.isUsingItem();
    }
}
