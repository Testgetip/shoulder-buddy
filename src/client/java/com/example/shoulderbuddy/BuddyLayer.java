package com.example.shoulderbuddy;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class BuddyLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath("shoulderbuddy", "textures/entity/buddy.png");

    private final BuddyModel buddy;

    public BuddyLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent, BuddyModel buddy) {
        super(parent);
        this.buddy = buddy;
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector queue, int light,
                       AvatarRenderState state, float yRot, float xRot) {
        Minecraft mc = Minecraft.getInstance();
        // Only on your own character, and hidden while you are invisible.
        if (mc.player == null || state.id != mc.player.getId() || state.isInvisible) {
            return;
        }

        pose.pushPose();
        // Follow your body, so he stays seated when you sneak or swim.
        getParentModel().body.translateAndRotate(pose);
        queue.submitModel(buddy, state, pose, RenderTypes.entityCutoutNoCull(TEXTURE),
                light, OverlayTexture.NO_OVERLAY, state.outlineColor, null);
        pose.popPose();
    }
}
