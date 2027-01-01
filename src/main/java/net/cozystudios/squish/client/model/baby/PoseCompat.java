package net.cozystudios.squish.client.model.baby;

import net.minecraft.client.model.geom.PartPose;

final class PoseCompat {

    private PoseCompat() {}

    static float x(PartPose pose) {
        //? if >=1.21.2 {
        /*return pose.x();
        *///?} else {
        return pose.x;
        //?}
    }

    static float y(PartPose pose) {
        //? if >=1.21.2 {
        /*return pose.y();
        *///?} else {
        return pose.y;
        //?}
    }

    static float z(PartPose pose) {
        //? if >=1.21.2 {
        /*return pose.z();
        *///?} else {
        return pose.z;
        //?}
    }
}
