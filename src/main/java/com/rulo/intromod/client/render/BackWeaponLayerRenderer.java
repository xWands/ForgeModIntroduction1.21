package com.rulo.intromod.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.rulo.intromod.util.IBackWeapon;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/**
 * プレイヤーの背中にアイテムを描画するレイヤー
 */
public class BackWeaponLayerRenderer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    public BackWeaponLayerRenderer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                       AbstractClientPlayer player, float limbSwing, float limbSwingAmount,
                       float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {

        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof IBackWeapon backWeapon)) {
            return;
        }

        // 抜刀中は背中に表示しない
        if (!backWeapon.shouldShowOnBack(player)) {
            return;
        }

        poseStack.pushPose();

        // プレイヤーモデルの body ボーンに追従
        getParentModel().body.translateAndRotate(poseStack);

        // 背中の位置調整
        poseStack.translate(0.0D, 0.0D, 0.25D);
        poseStack.scale(1.8F, 1.8F, 1.8F);
        poseStack.mulPose(Axis.XP.rotationDegrees(180));

        // アイテム描画
        Minecraft.getInstance().getItemRenderer().renderStatic(
                stack,
                ItemDisplayContext.FIXED,
                packedLight,
                OverlayTexture.NO_OVERLAY,
                poseStack,
                buffer,
                player.level(),
                0
        );

        poseStack.popPose();
    }
}