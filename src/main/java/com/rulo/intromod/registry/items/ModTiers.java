package com.rulo.intromod.registry.items;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

public enum ModTiers implements Tier {
    // 耐久値, 採掘速度, 攻撃力補正, 採掘レベル, エンチャント適正, 修理素材
    MAGNET_SPIKE(2500, 9.0F, 5.0F, 4, 20, Ingredient.of(Items.NETHERITE_INGOT));

    private final int uses;               // 耐久値
    private final float speed;            // 採掘速度
    private final float attackDamage;     // 攻撃力補正
    private final int level;              // 採掘レベル
    private final int enchantmentValue;   // エンチャント適正
    private final Ingredient repairIngredient; // 修理素材

    ModTiers(int uses, float speed, float attackDamage, int level, int enchantmentValue, Ingredient repairIngredient) {
        this.uses = uses;
        this.speed = speed;
        this.attackDamage = attackDamage;
        this.level = level;
        this.enchantmentValue = enchantmentValue;
        this.repairIngredient = repairIngredient;
    }

    @Override
    public int getUses() {
        return uses;
    }

    @Override
    public float getSpeed() {
        return speed;
    }

    @Override
    public float getAttackDamageBonus() {
        return attackDamage;
    }

    @Override
    public @NotNull TagKey<Block> getIncorrectBlocksForDrops() {
        return BlockTags.INCORRECT_FOR_NETHERITE_TOOL; // ネザライトと同じ扱いにする
    }

    @Override
    public int getEnchantmentValue() {
        return enchantmentValue;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return repairIngredient;
    }
}