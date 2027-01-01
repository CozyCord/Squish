package net.cozystudios.squish.client.model.backport;

import com.google.common.collect.MapMaker;
import net.cozystudios.squish.client.animation.backport.BabyAnimation;
import net.cozystudios.squish.client.animation.backport.BabyAxolotlAnimations;
import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.AxolotlEntity;

import java.util.EnumMap;
import java.util.Map;

public class BabyAxolotlModel extends SquishModel<AxolotlEntity> {
    private final Map<AxolotlEntity, Activity> activities = new MapMaker().weakKeys().makeMap();
    private final Map<Move, BabyAnimation.Rig> moves = new EnumMap<>(Move.class);

    public BabyAxolotlModel(ModelPart root) {
        super(root);
        for (Move move : Move.values()) this.moves.put(move, move.animation.rig(root));
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData meshdefinition = new ModelData();
        ModelPartData partdefinition = meshdefinition.getRoot();
        ModelPartData root = partdefinition.addChild("root", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 24.0F, 0.0F));
        ModelPartData body = root.addChild(
            "body",
            ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-2.0F, -0.75F, -2.75F, 4.0F, 2.0F, 6.0F, new Dilation(0.0F))
                .uv(0, 12)
                .cuboid(0.0F, -1.75F, -2.75F, 0.0F, 3.0F, 5.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, -1.25F, 1.75F)
        );
        body.addChild(
            "right_front_leg",
            ModelPartBuilder.create().uv(20, 16).cuboid(-3.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new Dilation(0.0F)),
            ModelTransform.pivot(-2.0F, 0.25F, -1.25F)
        );
        ModelPartData right_leg = body.addChild(
            "right_hind_leg", ModelPartBuilder.create(), ModelTransform.of(-2.0F, 0.25F, 1.75F, 0.0F, 1.5708F, 1.5708F)
        );
        right_leg.addChild(
            "right_leg_r1",
            ModelPartBuilder.create().uv(20, 14).cuboid(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new Dilation(0.0F)),
            ModelTransform.of(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 1.5708F)
        );
        body.addChild(
            "left_front_leg",
            ModelPartBuilder.create().uv(20, 13).cuboid(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new Dilation(0.0F)),
            ModelTransform.pivot(2.0F, 0.25F, -1.25F)
        );
        body.addChild(
            "left_hind_leg",
            ModelPartBuilder.create().uv(20, 14).cuboid(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new Dilation(0.0F)),
            ModelTransform.pivot(2.0F, 0.25F, 1.75F)
        );
        body.addChild(
            "tail",
            ModelPartBuilder.create().uv(10, 9).cuboid(0.0F, -1.5F, -1.0F, 0.0F, 3.0F, 8.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, -0.25F, 3.25F)
        );
        ModelPartData head = body.addChild(
            "head",
            ModelPartBuilder.create().uv(0, 8).cuboid(-3.0F, -2.0F, -4.0F, 6.0F, 3.0F, 4.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 0.25F, -2.75F)
        );
        head.addChild(
            "left_gills",
            ModelPartBuilder.create().uv(20, 8).cuboid(0.0F, -3.5F, 0.0F, 3.0F, 5.0F, 0.0F, new Dilation(0.0F)),
            ModelTransform.pivot(3.0F, -0.5F, -2.0F)
        );
        head.addChild(
            "right_gills",
            ModelPartBuilder.create().uv(20, 3).cuboid(-3.0F, -3.5F, 0.0F, 3.0F, 5.0F, 0.0F, new Dilation(0.0F)),
            ModelTransform.pivot(-3.0F, -0.5F, -2.0F)
        );
        head.addChild(
            "top_gills",
            ModelPartBuilder.create().uv(20, 0).cuboid(-3.0F, -3.0F, 0.0F, 6.0F, 3.0F, 0.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, -2.0F, -2.0F)
        );
        return TexturedModelData.of(meshdefinition, 32, 32);
    }

    @Override
    protected void pose(AxolotlEntity axolotl, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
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

        private static Move of(AxolotlEntity axolotl) {
            if (axolotl.isPlayingDead()) return PLAY_DEAD;
            boolean wet = axolotl.isTouchingWater();
            boolean grounded = axolotl.isOnGround();
            boolean moving = axolotl.limbAnimator.isLimbMoving() || axolotl.getPitch() != axolotl.prevPitch || axolotl.getYaw() != axolotl.prevYaw;
            if (!moving) return !wet ? REST : grounded ? REST_UNDERWATER : FLOAT;
            if (wet && !grounded) return SWIM;
            return !wet && grounded ? WALK : WALK_UNDERWATER;
        }
    }
}
