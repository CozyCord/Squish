package net.cozystudios.squish.client.animation.backport;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.AnimationState;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BabyAnimation {
    private final float length;
    private final boolean looping;
    private final List<Channel> channels = new ArrayList<>();

    private BabyAnimation(float length, boolean looping) {
        this.length = length;
        this.looping = looping;
    }

    public static BabyAnimation once(float seconds) {
        return new BabyAnimation(seconds, false);
    }

    public static BabyAnimation looped(float seconds) {
        return new BabyAnimation(seconds, true);
    }

    public static Frame line(float time, float x, float y, float z) {
        return new Frame(time, new Vector3f(x, y, z), false);
    }

    public static Frame curve(float time, float x, float y, float z) {
        return new Frame(time, new Vector3f(x, y, z), true);
    }

    public BabyAnimation move(String part, Frame... frames) {
        return this.add(part, Target.MOVE, frames);
    }

    public BabyAnimation turn(String part, Frame... frames) {
        return this.add(part, Target.TURN, frames);
    }

    public BabyAnimation grow(String part, Frame... frames) {
        return this.add(part, Target.GROW, frames);
    }

    private BabyAnimation add(String part, Target target, Frame... frames) {
        for (Frame frame : frames) target.convert(frame.value);
        this.channels.add(new Channel(part, target, frames));
        return this;
    }

    public Rig rig(ModelPart root) {
        Map<String, ModelPart> parts = new HashMap<>();
        for (Channel channel : this.channels) parts.computeIfAbsent(channel.part, name -> find(root, name));
        return new Rig(this, parts);
    }

    private static ModelPart find(ModelPart root, String name) {
        if (name.equals("root")) return root;
        List<ModelPart> found = new ArrayList<>();
        root.getAllParts().forEach(part -> {
            if (part.hasChild(name)) found.add(part.getChild(name));
        });
        if (found.isEmpty()) throw new IllegalArgumentException("Missing model part " + name);
        return found.get(0);
    }

    public record Frame(float time, Vector3f value, boolean curved) {
    }

    private record Channel(String part, Target target, Frame[] frames) {

        private void apply(ModelPart part, float seconds, float strength) {
            int next = 0;
            while (next < this.frames.length && seconds > this.frames[next].time) next++;
            int from = Math.max(next - 1, 0);
            int to = Math.min(from + 1, this.frames.length - 1);
            Frame start = this.frames[from];
            Frame end = this.frames[to];
            float progress = from == to ? 0.0F : Mth.clamp((seconds - start.time) / (end.time - start.time), 0.0F, 1.0F);
            Vector3f value = new Vector3f(start.value);
            if (end.curved) {
                Vector3f before = this.frames[Math.max(from - 1, 0)].value;
                Vector3f after = this.frames[Math.min(to + 1, this.frames.length - 1)].value;
                value.set(Mth.catmullrom(progress, before.x, start.value.x, end.value.x, after.x),
                        Mth.catmullrom(progress, before.y, start.value.y, end.value.y, after.y),
                        Mth.catmullrom(progress, before.z, start.value.z, end.value.z, after.z));
            } else {
                value.lerp(end.value, progress);
            }
            this.target.apply(part, value.mul(strength));
        }
    }

    private enum Target {
        MOVE {
            @Override
            void convert(Vector3f value) {
                value.y = -value.y;
            }

            @Override
            void apply(ModelPart part, Vector3f value) {
                part.x += value.x;
                part.y += value.y;
                part.z += value.z;
            }
        },
        TURN {
            @Override
            void convert(Vector3f value) {
                value.mul(Mth.DEG_TO_RAD);
            }

            @Override
            void apply(ModelPart part, Vector3f value) {
                part.xRot += value.x;
                part.yRot += value.y;
                part.zRot += value.z;
            }
        },
        GROW {
            @Override
            void convert(Vector3f value) {
                value.sub(1.0F, 1.0F, 1.0F);
            }

            @Override
            void apply(ModelPart part, Vector3f value) {
                part.xScale += value.x;
                part.yScale += value.y;
                part.zScale += value.z;
            }
        };

        abstract void convert(Vector3f value);

        abstract void apply(ModelPart part, Vector3f value);
    }

    public static final class Rig {
        private final BabyAnimation animation;
        private final Map<String, ModelPart> parts;

        private Rig(BabyAnimation animation, Map<String, ModelPart> parts) {
            this.animation = animation;
            this.parts = parts;
        }

        public void play(AnimationState state, float ageInTicks) {
            state.ifStarted(started -> this.play(getSeconds(started, ageInTicks)));
        }

        public void play(float seconds) {
            this.apply(seconds, 1.0F);
        }

        public void walk(float limbSwing, float limbSwingAmount, float speed, float strength) {
            this.apply(limbSwing * speed / 20.0F, Math.min(limbSwingAmount * strength, 1.0F));
        }

        private void apply(float seconds, float strength) {
            float time = this.animation.looping ? seconds % this.animation.length : seconds;
            for (Channel channel : this.animation.channels) channel.apply(this.parts.get(channel.part), time, strength);
        }

        private static float getSeconds(AnimationState state, float ageInTicks) {
            //? if >=1.21.2 {
            /*return state.getTimeInMillis(ageInTicks) / 1000.0F;
            *///?} else {
            state.updateTime(ageInTicks, 1.0F);
            return state.getAccumulatedTime() / 1000.0F;
            //?}
        }
    }
}
