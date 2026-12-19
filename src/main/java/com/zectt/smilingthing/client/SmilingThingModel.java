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

    public SmilingThingModel(ModelPart root) {
        this.root = root;
        this.torso = root.getChild("torso");
        this.neck = root.getChild("neck");
        this.head = root.getChild("head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        CubeDeformation soft = new CubeDeformation(0.12F);
        root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-8.0F, -1.0F, -4.5F, 16.0F, 15.0F, 9.0F, soft)
                .texOffs(0, 25).addBox(-6.5F, 8.0F, -4.0F, 13.0F, 9.0F, 8.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 5.0F, 0.0F));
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
                .texOffs(30, 70).addBox(-4.4F, -1.4F, -5.55F, 8.8F, 6.5F, 1.1F, new CubeDeformation(0.0F))
                .texOffs(52, 70).addBox(-3.9F, 4.2F, -5.8F, 7.8F, 1.8F, 1.5F, new CubeDeformation(0.1F)),
                PartPose.ZERO);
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
        return LayerDefinition.create(mesh, 128, 96);
    }

    @Override public ModelPart root() { return root; }

    @Override public void setupAnim(SmilingThingEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        head.yRot = netHeadYaw * ((float)Math.PI / 180F);
        head.xRot = headPitch * ((float)Math.PI / 180F) + (float)Math.sin(ageInTicks * 0.035F) * 0.035F;
        neck.xRot = (float)Math.sin(ageInTicks * 0.025F) * 0.035F;
        head.y = -13.0F + (float)Math.sin(ageInTicks * 0.07F) * 0.22F;
        torso.xRot = (float)Math.sin(limbSwing * 0.55F) * limbSwingAmount * 0.08F;
    }
}
