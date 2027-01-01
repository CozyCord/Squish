package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.EquipmentSlot;

import java.util.List;
import java.util.Map;
import java.util.Set;

public final class BabyArmorModel {
    private static final CubeDeformation OUTER = new CubeDeformation(-0.1F, 0.5F, 0.3F);
    private static final CubeDeformation INNER = new CubeDeformation(-0.1F, 0.3F, 0.3F);
    private static final CubeDeformation PIGLIN = new CubeDeformation(0.7F);
    private static final Map<EquipmentSlot, Set<String>> PARTS = Map.of(
            EquipmentSlot.HEAD, Set.of("head"),
            EquipmentSlot.CHEST, Set.of("body", "left_arm", "right_arm"),
            EquipmentSlot.LEGS, Set.of("left_leg", "right_leg", "waist"),
            EquipmentSlot.FEET, Set.of("left_foot", "right_foot"));

    private BabyArmorModel() {}

    public static ModelPart create(EquipmentSlot slot, boolean piglin) {
        CubeDeformation size = piglin ? PIGLIN : slot == EquipmentSlot.LEGS ? INNER : OUTER;
        MeshDefinition mesh = piglin ? createBabyArmorMesh(size, 0.5F, -0.5F) : createBabyArmorMesh(size, 0.0F, 0.0F);
        for (String ear : List.of("right_ear", "left_ear")) {
            mesh.getRoot().getChild("head").addOrReplaceChild(ear, CubeListBuilder.create(), PartPose.ZERO);
        }
        ModelPart root = LayerDefinition.create(mesh, 64, 64).bakeRoot();
        keep(root, PARTS.get(slot));
        return root;
    }

    private static void keep(ModelPart root, Set<String> names) {
        for (String name : List.of("head", "body", "inner_body", "waist", "right_arm", "left_arm", "left_leg", "right_leg")) {
            root.getChild(name).skipDraw = !names.contains(name);
        }
        root.getChild("left_leg").getChild("right_foot").skipDraw = !names.contains("right_foot");
        root.getChild("right_leg").getChild("left_foot").skipDraw = !names.contains("left_foot");
    }

    private static MeshDefinition createBabyArmorMesh(CubeDeformation g, float armX, float armY) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild(
            "head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -7.0F, -4.5F, 9.0F, 8.0F, 8.0F, g), PartPose.offset(0.0F, 15.0F, 0.0F)
        );
        root.addOrReplaceChild(
            "body", CubeListBuilder.create().texOffs(0, 17).addBox(-3.0F, -3.0F, -1.5F, 6.0F, 5.0F, 3.0F, g), PartPose.offset(0.0F, 18.0F, 0.0F)
        );
        root.addOrReplaceChild(
            "waist", CubeListBuilder.create().texOffs(0, 36).addBox(-3.0F, -1.2F, -1.49F, 5.9F, 2.0F, 2.9F, g.extend(-0.1F)), PartPose.offset(0.0F, 19.0F, 0.0F)
        );
        root.addOrReplaceChild(
            "right_arm",
            CubeListBuilder.create().texOffs(30, 25).addBox(-1.0F, 0.0F, -1.53F, 2.0F, 5.0F, 3.0F, g),
            PartPose.offset(-3.5F - armX, 15.5F + armY, 0.0F)
        );
        root.addOrReplaceChild(
            "left_arm",
            CubeListBuilder.create().texOffs(30, 17).addBox(-1.0F, 0.0F, -1.53F, 2.0F, 5.0F, 3.0F, g),
            PartPose.offset(3.5F + armX, 15.5F + armY, 0.0F)
        );
        root.addOrReplaceChild(
            "inner_body", CubeListBuilder.create().texOffs(0, 17).addBox(-3.0F, -3.0F, -1.5F, 6.0F, 5.0F, 3.0F, g), PartPose.offset(0.0F, 18.0F, 0.0F)
        );
        PartDefinition rightLeg = root.addOrReplaceChild(
            "left_leg",
            CubeListBuilder.create().texOffs(18, 24).addBox(-2.0F, -0.2F, -2.0F, 3.0F, 4.0F, 3.0F, g.extend(-0.1F)),
            PartPose.offset(1.5F, 20.0F, 0.5F)
        );
        PartDefinition leftLeg = root.addOrReplaceChild(
            "right_leg",
            CubeListBuilder.create().texOffs(18, 17).addBox(-1.0F, -0.2F, -2.0F, 3.0F, 4.0F, 3.0F, g.extend(-0.1F)),
            PartPose.offset(-1.5F, 20.0F, 0.5F)
        );
        rightLeg.addOrReplaceChild(
            "right_foot", CubeListBuilder.create().texOffs(0, 25).addBox(-2.0F, 2.9F, -2.0F, 3.0F, 1.0F, 3.0F, g), PartPose.offset(0.0F, 0.0F, 0.0F)
        );
        leftLeg.addOrReplaceChild(
            "left_foot",
            CubeListBuilder.create().texOffs(0, 29).mirror().addBox(-1.0F, 2.9F, -2.0F, 3.0F, 1.0F, 3.0F, g).mirror(false),
            PartPose.offset(0.0F, 0.0F, 0.0F)
        );
        head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
        return mesh;
    }
}
