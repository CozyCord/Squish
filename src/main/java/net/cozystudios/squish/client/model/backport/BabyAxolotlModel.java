package net.cozystudios.squish.client.model.backport;

import com.google.common.collect.MapMaker;
import net.cozystudios.squish.client.animation.backport.BabyAnimation;
import net.cozystudios.squish.client.animation.backport.BabyAxolotlAnimations;
import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.animal.axolotl.Axolotl;

import java.util.EnumMap;
import java.util.Map;

public class BabyAxolotlModel extends SquishModel<Axolotl> {
    private final Map<Axolotl, Activity> activities = new MapMaker().weakKeys().makeMap();
    private final Map<Move, BabyAnimation.Rig> moves = new EnumMap<>(Move.class);

    public BabyAxolotlModel(ModelPart root) {
        super(root);
        for (Move move : Move.values()) this.moves.put(move, move.animation.rig(root));
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild(
            "body",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-2.0F, -0.75F, -2.75F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 12)
                .addBox(0.0F, -1.75F, -2.75F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, -1.25F, 1.75F)
        );
        body.addOrReplaceChild(
            "right_front_leg",
            CubeListBuilder.create().texOffs(20, 16).addBox(-3.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)),
            PartPose.offset(-2.0F, 0.25F, -1.25F)
        );
        PartDefinition right_leg = body.addOrReplaceChild(
            "right_hind_leg", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0F, 0.25F, 1.75F, 0.0F, 1.5708F, 1.5708F)
        );
        right_leg.addOrReplaceChild(
            "right_leg_r1",
            CubeListBuilder.create().texOffs(20, 14).addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 1.5708F)
        );
        body.addOrReplaceChild(
            "left_front_leg",
            CubeListBuilder.create().texOffs(20, 13).addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)),
            PartPose.offset(2.0F, 0.25F, -1.25F)
        );
        body.addOrReplaceChild(
            "left_hind_leg",
            CubeListBuilder.create().texOffs(20, 14).addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)),
            PartPose.offset(2.0F, 0.25F, 1.75F)
        );
        body.addOrReplaceChild(
            "tail",
            CubeListBuilder.create().texOffs(10, 9).addBox(0.0F, -1.5F, -1.0F, 0.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, -0.25F, 3.25F)
        );
        PartDefinition head = body.addOrReplaceChild(
            "head",
            CubeListBuilder.create().texOffs(0, 8).addBox(-3.0F, -2.0F, -4.0F, 6.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, 0.25F, -2.75F)
        );
        head.addOrReplaceChild(
            "left_gills",
            CubeListBuilder.create().texOffs(20, 8).addBox(0.0F, -3.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)),
            PartPose.offset(3.0F, -0.5F, -2.0F)
        );
        head.addOrReplaceChild(
            "right_gills",
            CubeListBuilder.create().texOffs(20, 3).addBox(-3.0F, -3.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)),
            PartPose.offset(-3.0F, -0.5F, -2.0F)
        );
        head.addOrReplaceChild(
            "top_gills",
            CubeListBuilder.create().texOffs(20, 0).addBox(-3.0F, -3.0F, 0.0F, 6.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, -2.0F, -2.0F)
        );
        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    protected void pose(Axolotl axolotl, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        Move move = Move.of(axolotl);
        Activity activity = this.activities.computeIfAbsent(axolotl, key -> new Activity());
        activity.update(move, ageInTicks);
        float seconds = (ageInTicks - activity.start) / 20.0F;
        if (move == Move.WALK) {
            this.moves.get(Move.WALK).walk(limbSwing, limbSwingAmount, 15.0F, 30.0F);
            this.moves.get(Move.WALK_UNDERWATER).play(seconds);
        } else {
            this.moves.get(move).play(seconds);
        }
    }

    private static final class Activity {
        private Move move;
        private float start;

        private void update(Move move, float age) {
            if (this.move == move) return;
            this.move = move;
            this.start = age;
        }
    }

    private enum Move {
        PLAY_DEAD(BabyAxolotlAnimations.PLAY_DEAD),
        SWIM(BabyAxolotlAnimations.SWIM),
        WALK(BabyAxolotlAnimations.WALK),
        WALK_UNDERWATER(BabyAxolotlAnimations.WALK_UNDERWATER),
        FLOAT(BabyAxolotlAnimations.IDLE_UNDERWATER),
        REST_UNDERWATER(BabyAxolotlAnimations.IDLE_SEAFLOOR),
        REST(BabyAxolotlAnimations.IDLE);

        private final BabyAnimation animation;

        Move(BabyAnimation animation) {
            this.animation = animation;
        }

        private static Move of(Axolotl axolotl) {
            if (axolotl.isPlayingDead()) return PLAY_DEAD;
            boolean wet = axolotl.isInWater();
            boolean grounded = axolotl.onGround();
            boolean moving = axolotl.walkAnimation.isMoving() || axolotl.getXRot() != axolotl.xRotO || axolotl.getYRot() != axolotl.yRotO;
            if (!moving) return !wet ? REST : grounded ? REST_UNDERWATER : FLOAT;
            if (wet && !grounded) return SWIM;
            return !wet && grounded ? WALK : WALK_UNDERWATER;
        }
    }
}
