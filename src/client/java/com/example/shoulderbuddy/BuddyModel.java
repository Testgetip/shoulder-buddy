package com.example.shoulderbuddy;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;

/**
 * Units are pixels (1/16 block). Y points DOWN, -Z is forward, 0,0,0 is your neck.
 */
public class BuddyModel extends EntityModel<AvatarRenderState> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath("shoulderbuddy", "buddy"), "main");

    private final ModelPart head;
    private final ModelPart leftEyelid;
    private final ModelPart rightEyelid;
    private final ModelPart halo;
    private final ModelPart peaceArm;

    public BuddyModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.leftEyelid = head.getChild("left_eyelid");
        this.rightEyelid = head.getChild("right_eyelid");
        this.halo = head.getChild("halo");
        this.peaceArm = root.getChild("peace_forearm");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-3, -11, 4, 6, 8, 4), PartPose.ZERO);
        root.addOrReplaceChild("hips", CubeListBuilder.create()
                .texOffs(20, 14).addBox(-4, -3, 4.5F, 8, 3, 3), PartPose.ZERO);
        root.addOrReplaceChild("hood", CubeListBuilder.create()
                .texOffs(0, 50).addBox(-3, -11.5F, 7.5F, 6, 3, 2), PartPose.ZERO);

        // Legs: thighs rest on your shoulders, beside your neck; shins hang over your chest.
        for (int side = -1; side <= 1; side += 2) {
            String name = side < 0 ? "right" : "left";
            root.addOrReplaceChild(name + "_thigh", CubeListBuilder.create()
                            .texOffs(0, 26).addBox(-1.5F, 0, -1.5F, 3, 10, 3),
                    PartPose.offsetAndRotation(side * 5.5F, -1.5F, 6, -1.5708F, 0, 0));
            PartDefinition shin = root.addOrReplaceChild(name + "_shin", CubeListBuilder.create()
                            .texOffs(12, 26).addBox(-1.5F, 0, -1.5F, 3, 8, 3),
                    PartPose.offsetAndRotation(side * 5.5F, -1.5F, -3.6F, 0.05F, 0, 0));
            shin.addOrReplaceChild("shoe", CubeListBuilder.create()
                    .texOffs(24, 26).addBox(-1.5F, 7, -2.8F, 3, 2, 4, new CubeDeformation(0.2F)), PartPose.ZERO);
        }

        // His left hand rests on top of your head.
        root.addOrReplaceChild("resting_arm", CubeListBuilder.create()
                        .texOffs(38, 26).addBox(-1, 0, -1, 2, 8, 2),
                PartPose.offsetAndRotation(4, -10, 6, -1.42F, 0.3F, 0));

        // His right hand makes a peace sign.
        root.addOrReplaceChild("peace_upper_arm", CubeListBuilder.create()
                        .texOffs(46, 26).addBox(-1, 0, -1, 2, 4, 2),
                PartPose.offsetAndRotation(-4, -10, 6, 0, 0, 0.7F));
        PartDefinition forearm = root.addOrReplaceChild("peace_forearm", CubeListBuilder.create()
                        .texOffs(54, 26).addBox(-1, -4, -1, 2, 4, 2),
                PartPose.offset(-6.6F, -7, 6));
        for (int side = -1; side <= 1; side += 2) {
            forearm.addOrReplaceChild("finger" + (side + 1), CubeListBuilder.create()
                            .texOffs(0, 40).addBox(-0.5F, -2, -0.5F, 1, 2, 1),
                    PartPose.offsetAndRotation(side * 0.5F, -4, 0, 0, 0, side * 0.3F));
        }

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.5F, -7, -3.5F, 7, 7, 7)
                        .texOffs(28, 0).addBox(-3.5F, -7, -3.5F, 7, 7, 7, new CubeDeformation(0.4F)),
                PartPose.offset(0, -11, 6));
        head.addOrReplaceChild("left_eyelid", CubeListBuilder.create()
                .texOffs(0, 48).addBox(0.5F, -4, -3.52F, 2, 2, 0), PartPose.ZERO);
        head.addOrReplaceChild("right_eyelid", CubeListBuilder.create()
                .texOffs(0, 48).addBox(-2.5F, -4, -3.52F, 2, 2, 0), PartPose.ZERO);
        head.addOrReplaceChild("flower", CubeListBuilder.create()
                        .texOffs(4, 40).addBox(-1.5F, -1.5F, -1, 3, 3, 2),
                PartPose.offsetAndRotation(3.6F, -5.8F, -2.8F, 0, -0.5F, 0.3F));
        head.addOrReplaceChild("halo", CubeListBuilder.create()
                        .texOffs(14, 40).addBox(-4, 0, -4, 8, 1, 1)
                        .texOffs(14, 40).addBox(-4, 0, 3, 8, 1, 1)
                        .texOffs(32, 40).addBox(-4, 0, -3, 1, 1, 6)
                        .texOffs(32, 40).addBox(3, 0, -3, 1, 1, 6),
                PartPose.offset(0, -10.5F, 0));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(AvatarRenderState state) {
        super.setupAnim(state); // resets every part to its starting pose
        float time = state.ageInTicks;

        // He looks partly where you look.
        head.yRot = state.yRot * 0.0174533F * 0.5F;
        head.zRot = (float) Math.sin(time * 0.05F) * 0.06F;

        // Blink every 4 seconds.
        boolean blinking = time % 80 < 3;
        leftEyelid.visible = blinking;
        rightEyelid.visible = blinking;

        halo.y += (float) Math.sin(time * 0.1F) * 0.4F;
        peaceArm.zRot = (float) Math.sin(time * 0.08F) * 0.08F;
    }
}
