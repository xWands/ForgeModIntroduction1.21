package com.rulo.intromod.client.render;

import com.rulo.intromod.util.IBackWeapon;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;


/**
 * クライアント専用イベント
 */
@Mod.EventBusSubscriber(modid = "intromod", value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientEvents {

    @SubscribeEvent
    public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
        // default, slim 両方のスキンを取得して処理
        event.getSkinMap().values().forEach(renderer -> {
            if (renderer instanceof PlayerRenderer) {
                PlayerRenderer playerRenderer = (PlayerRenderer) renderer;
                playerRenderer.addLayer(new BackWeaponLayerRenderer(playerRenderer));
            }
        });
    }

    @Mod.EventBusSubscriber(modid = "intromod", value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class ForgeEvents {
        @SubscribeEvent
        public static void onRenderHand(RenderHandEvent event) {
            if (event.getItemStack().getItem() instanceof IBackWeapon weapon) {
                if (weapon.shouldShowOnBack(event.getPlayer())) {
                    event.setCanceled(true);
                }
            }
        }
    }
}