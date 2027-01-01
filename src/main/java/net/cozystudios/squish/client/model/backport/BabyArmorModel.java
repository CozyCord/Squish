package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.EquipmentSlot;

import java.util.List;
import java.util.Map;
import java.util.Set;

public final class BabyArmorModel {
    private static final Dilation OUTER = new Dilation(-0.1F, 0.5F, 0.3F);
    private static final Dilation INNER = new Dilation(-0.1F, 0.3F, 0.3F);
    private static final Dilation PIGLIN = new Dilation(0.7F);
    private static final Map<EquipmentSlot, Set<String>> PARTS = Map.of(
            EquipmentSlot.HEAD, Set.of("head"),
            EquipmentSlot.CHEST, Set.of("body", "left_arm", "right_arm"),
            EquipmentSlot.LEGS, Set.of("left_leg", "right_leg", "waist"),
            EquipmentSlot.FEET, Set.of("left_foot", "right_foot"));

    private BabyArmorModel() {}

    public static ModelPart create(EquipmentSlot slot, boolean piglin) {
        Dilation size = piglin ? PIGLIN : slot == EquipmentSlot.LEGS ? INNER : OUTER;
        ModelData mesh = piglin ? createBabyArmorMesh(size, 0.5F, -0.5F) : createBabyArmorMesh(size, 0.0F, 0.0F);
        for (String ear : List.of("right_ear", "left_ear")) {
            mesh.getRoot().getChild("head").addChild(ear, ModelPartBuilder.create(), ModelTransform.NONE);
        }
        ModelPart root = TexturedModelData.of(mesh, 64, 64).createModel();
        keep(root, PARTS.get(slot));
        return root;
    }

    private static void keep(ModelPart root, Set<String> names) {
        for (String name : List.of("head", "body", "inner_body", "waist", "right_arm", "left_arm", "left_leg", "right_leg")) {
            root.getChild(name).hidden = !names.contains(name);
        }
        root.getChild("left_leg").getChild("right_foot").hidden = !names.contains("right_foot");
        root.getChild("right_leg").getChild("left_foot").hidden = !names.contains("left_foot");
    }

    private static ModelData createBabyArmorMesh(Dilation g, float armX, float armY) {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        ModelPartData head = root.addChild(
            "head", ModelPartBuilder.create().uv(0, 0).cuboid(-4.5F, -7.0F, -4.5F, 9.0F, 8.0F, 8.0F, g), ModelTransform.pivot(0.0F, 15.0F, 0.0F)
        );
        root.addChild(
            "body", ModelPartBuilder.create().uv(0, 17).cuboid(-3.0F, -3.0F, -1.5F, 6.0F, 5.0F, 3.0F, g), ModelTransform.pivot(0.0F, 18.0F, 0.0F)
        );
        root.addChild(
            "waist", ModelPartBuilder.create().uv(0, 36).cuboid(-3.0F, -1.2F, -1.49F, 5.9F, 2.0F, 2.9F, g.add(-0.1F)), ModelTransform.pivot(0.0F, 19.0F, 0.0F)
        );
        root.addChild(
            "right_arm",
            ModelPartBuilder.create().uv(30, 25).cuboid(-1.0F, 0.0F, -1.53F, 2.0F, 5.0F, 3.0F, g),
            ModelTransform.pivot(-3.5F - armX, 15.5F + armY, 0.0F)
        );
        root.addChild(
            "left_arm",
            ModelPartBuilder.create().uv(30, 17).cuboid(-1.0F, 0.0F, -1.53F, 2.0F, 5.0F, 3.0F, g),
            ModelTransform.pivot(3.5F + armX, 15.5F + armY, 0.0F)
        );
        root.addChild(
            "inner_body", ModelPartBuilder.create().uv(0, 17).cuboid(-3.0F, -3.0F, -1.5F, 6.0F, 5.0F, 3.0F, g), ModelTransform.pivot(0.0F, 18.0F, 0.0F)
        );
        ModelPartData rightLeg = root.addChild(
            "left_leg",
            ModelPartBuilder.create().uv(18, 24).cuboid(-2.0F, -0.2F, -2.0F, 3.0F, 4.0F, 3.0F, g.add(-0.1F)),
            ModelTransform.pivot(1.5F, 20.0F, 0.5F)
        );
        ModelPartData leftLeg = root.addChild(
            "right_leg",
            ModelPartBuilder.create().uv(18, 17).cuboid(-1.0F, -0.2F, -2.0F, 3.0F, 4.0F, 3.0F, g.add(-0.1F)),
            ModelTransform.pivot(-1.5F, 20.0F, 0.5F)
        );
        rightLeg.addChild(
            "right_foot", ModelPartBuilder.create().uv(0, 25).cuboid(-2.0F, 2.9F, -2.0F, 3.0F, 1.0F, 3.0F, g), ModelTransform.pivot(0.0F, 0.0F, 0.0F)
        );
        leftLeg.addChild(
            "left_foot",
            ModelPartBuilder.create().uv(0, 29).mirrored().cuboid(-1.0F, 2.9F, -2.0F, 3.0F, 1.0F, 3.0F, g).mirrored(false),
            ModelTransform.pivot(0.0F, 0.0F, 0.0F)
        );
        head.addChild("hat", ModelPartBuilder.create(), ModelTransform.NONE);
        return mesh;
    }
}
