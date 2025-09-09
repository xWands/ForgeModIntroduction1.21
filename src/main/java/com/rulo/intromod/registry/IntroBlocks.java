package com.rulo.intromod.registry;

import com.rulo.intromod.IntroMod;
import joptsimple.internal.AbbreviationMap;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class IntroBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, IntroMod.MOD_ID);
    //ブロックの追加
    public static final RegistryObject<Block> SALT_BLOCK = registerBlockWithItem("salt_block",()
        -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_BLOCK)));
    public static AbbreviationMap<Object> saltBLock;

    private static <T extends Block> RegistryObject<T> registerBlockWithItem(String name, Supplier<T> supplier) {
        RegistryObject<T> block = BLOCKS.register(name,supplier);
        IntroItems.ITEMS.register(name,()
                -> new BlockItem(block.get(),new Item.Properties()));
        return block;
    }

    //イベントバスに登録
    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
