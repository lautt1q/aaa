package com.zectt.smilingthing.client;

import com.zectt.smilingthing.SmilingThingMod;
import com.zectt.smilingthing.entity.SmilingThingEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;

public class SmilingThingModel extends HierarchicalModel<SmilingThingEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(new ResourceLocation(SmilingThingMod.MODID, "smiling_thing"), "main");
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart neck;
    private final ModelPart torso;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart leftArm;
    private final ModelPart rightArm;

    public SmilingThingModel(ModelPart root) {
        this.root = root;
        this.torso = root.getChild("torso");
        this.neck = root.getChild("neck");
        this.head = root.getChild("head");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        CubeDeformation soft = new CubeDeformation(0.12F);
        PartDefinition torso = root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5.2F, -1.0F, -3.2F, 10.4F, 22.0F, 6.4F, new CubeDeformation(0.18F))
                .texOffs(0, 25).addBox(-4.0F, 8.0F, -3.8F, 8.0F, 13.0F, 7.6F, new CubeDeformation(0.08F)),
                PartPose.offset(0.0F, 5.0F, 0.0F));
        // Jagged, uneven spines break the creature's outline like the silhouette in the reference.
        for (int i = 0; i < 7; i++) {
            float y = 1.0F + i * 2.55F;
            float side = (i % 2 == 0) ? -1.0F : 1.0F;
            torso.addOrReplaceChild("spine_left_" + i, CubeListBuilder.create().texOffs(112, 0)
                    .addBox(side < 0 ? -8.0F : 3.0F, -1.0F, -0.65F, 5.0F + (i % 3), 1.25F, 1.3F, new CubeDeformation(0.02F)),
                    PartPose.offset(0.0F, y, 0.0F));
            torso.addOrReplaceChild("spine_right_" + i, CubeListBuilder.create().texOffs(112, 8)
                    .addBox(side > 0 ? -8.5F : 3.0F, -0.5F, -0.55F, 5.5F, 1.0F, 1.1F, new CubeDeformation(0.02F)),
                    PartPose.offset(0.0F, y + 0.8F, 0.0F));
        }
        // Thin raised ridges and torn-looking shoulder protrusions.
        torso.addOrReplaceChild("sternum_ridge", CubeListBuilder.create().texOffs(80, 72)
                .addBox(-1.1F, 1.0F, -3.75F, 2.2F, 15.0F, 0.55F), PartPose.ZERO);
        torso.addOrReplaceChild("left_shoulder_hook", CubeListBuilder.create().texOffs(112, 18)
                .addBox(-1.0F, -2.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.04F)),
                PartPose.offset(6.0F, 0.0F, 0.0F));
        torso.addOrReplaceChild("right_shoulder_hook", CubeListBuilder.create().texOffs(112, 18)
                .addBox(-1.0F, -2.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.04F)),
                PartPose.offset(-6.0F, 1.0F, 0.0F));
        root.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-3.2F, -10.0F, -3.0F, 6.4F, 18.0F, 6.0F, soft)
                .texOffs(42, 25).addBox(-2.5F, -6.0F, -3.5F, 5.0F, 12.0F, 1.0F, new CubeDeformation(0.05F)),
                PartPose.offset(0.0F, 2.0F, 0.0F));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 45).addBox(-6.5F, -9.0F, -5.0F, 13.0F, 12.0F, 10.0F, new CubeDeformation(0.25F))
                .texOffs(46, 45).addBox(-5.6F, -10.0F, -4.0F, 11.2F, 4.0F, 8.0F, new CubeDeformation(0.15F))
                .texOffs(0, 69).addBox(-4.8F, -1.0F, -5.2F, 9.6F, 5.0F, 1.2F, new CubeDeformation(0.1F)),
                PartPose.offset(0.0F, -13.0F, 0.0F));
        // Deep, permanently open mouth and heavy lower lip.
        head.addOrReplaceChild("mouth", CubeListBuilder.create()
                .texOffs(30, 70).addBox(-4.4F, -1.4F, -5.55F, 8.8F, 7.0F, 1.1F, new CubeDeformation(0.0F))
                .texOffs(52, 70).addBox(-3.9F, 4.8F, -5.8F, 7.8F, 1.8F, 1.5F, new CubeDeformation(0.1F))
                .texOffs(80, 56).addBox(-3.7F, -1.7F, -5.9F, 0.8F, 2.6F, 0.7F)
                .texOffs(80, 56).addBox(-1.9F, -1.9F, -5.9F, 0.8F, 2.9F, 0.7F)
                .texOffs(80, 56).addBox(0.2F, -1.7F, -5.9F, 0.8F, 2.6F, 0.7F)
                .texOffs(80, 56).addBox(2.1F, -1.8F, -5.9F, 0.8F, 2.7F, 0.7F),
                PartPose.ZERO);
        // Needle-like whiskers radiate from the red mask, unevenly placed.
        for (int i = 0; i < 6; i++) {
            float y = -7.0F + i * 1.75F;
            float side = (i % 2 == 0) ? -1.0F : 1.0F;
            head.addOrReplaceChild("facial_tendril_" + i, CubeListBuilder.create().texOffs(112, 30)
                    .addBox(side < 0 ? -9.0F : 5.0F, 0.0F, -0.5F, 4.0F, 0.65F, 0.65F),
                    PartPose.offset(0.0F, y, -1.0F));
        }
        // Large protruding eyes, with dark pupils and tiny wet highlights.
        for (int side : new int[]{-1, 1}) {
            String suffix = side < 0 ? "left" : "right";
            head.addOrReplaceChild(suffix + "_socket", CubeListBuilder.create()
                    .texOffs(0, 78).addBox(-2.45F, -2.45F, -1.0F, 4.9F, 4.9F, 2.0F, new CubeDeformation(0.22F)),
                    PartPose.offset(side * 3.0F, -3.4F, -4.8F));
            head.addOrReplaceChild(suffix + "_eye", CubeListBuilder.create()
                    .texOffs(18, 78).addBox(-1.75F, -1.75F, -1.25F, 3.5F, 3.5F, 1.7F, new CubeDeformation(0.12F)),
                    PartPose.offset(side * 3.0F, -3.4F, -6.0F));
            head.addOrReplaceChild(suffix + "_glint", CubeListBuilder.create()
                    .texOffs(30, 78).addBox(-0.42F, -0.55F, -0.2F, 0.8F, 0.9F, 0.3F),
                    PartPose.offset(side * 3.0F - 0.45F, -4.0F, -7.2F));
        }
        // Narrow, drooping arms fused into the glossy silhouette.
        root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(64, 0)
                .addBox(-2.0F, -1.0F, -2.0F, 4.0F, 17.0F, 4.0F, soft), PartPose.offset(8.0F, 5.0F, 0.0F));
        root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(64, 22)
                .addBox(-2.0F, -1.0F, -2.0F, 4.0F, 17.0F, 4.0F, soft), PartPose.offset(-8.0F, 5.0F, 0.0F));
        // Long, crooked legs and thin claw-like fingers create an unnaturally tall silhouette.
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(88, 0)
                .addBox(-2.0F, 0.0F, -2.2F, 4.0F, 19.0F, 4.4F, new CubeDeformation(0.08F)),
                PartPose.offset(3.5F, 18.0F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(88, 24)
                .addBox(-2.0F, 0.0F, -2.2F, 4.0F, 19.0F, 4.4F, new CubeDeformation(0.08F)),
                PartPose.offset(-3.5F, 18.0F, 0.0F));
        for (int side : new int[]{-1, 1}) {
            PartDefinition hand = root.getChild(side < 0 ? "right_arm" : "left_arm");
            for (int finger = 0; finger < 4; finger++) {
                hand.addOrReplaceChild("finger_" + finger, CubeListBuilder.create().texOffs(104, finger * 5)
                        .addBox(-0.45F, 0.0F, -0.55F, 0.9F, 7.0F, 1.1F, new CubeDeformation(0.02F)),
                        PartPose.offset((finger - 1.5F) * 0.9F, 14.0F, -0.1F));
            }
        }
        return LayerDefinition.create(mesh, 128, 96);
    }

    @Override public ModelPart root() { return root; }

    @Override public void setupAnim(SmilingThingEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        head.yRot = netHeadYaw * ((float)Math.PI / 180F);
        head.xRot = headPitch * ((float)Math.PI / 180F) + (float)Math.sin(ageInTicks * 0.035F) * 0.035F;
        neck.xRot = (float)Math.sin(ageInTicks * 0.025F) * 0.035F;
        head.y = -13.0F + (float)Math.sin(ageInTicks * 0.07F) * 0.22F;
        torso.xRot = (float)Math.sin(limbSwing * 0.55F) * limbSwingAmount * 0.08F;
        leftLeg.xRot = (float)Math.cos(limbSwing * 0.55F) * limbSwingAmount * 0.8F;
        rightLeg.xRot = (float)Math.cos(limbSwing * 0.55F + Math.PI) * limbSwingAmount * 0.8F;
        leftArm.xRot = (float)Math.cos(limbSwing * 0.55F + Math.PI) * limbSwingAmount * 0.65F - 0.12F;
        rightArm.xRot = (float)Math.cos(limbSwing * 0.55F) * limbSwingAmount * 0.65F - 0.12F;
    }
}
