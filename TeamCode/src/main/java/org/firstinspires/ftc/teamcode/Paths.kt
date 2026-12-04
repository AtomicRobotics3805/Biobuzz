package org.firstinspires.ftc.teamcode

import com.pedropathing.api.Paths
import com.pedropathing.api.Paths.curve
import com.pedropathing.api.Paths.line
import com.pedropathing.api.PoseFactory
import com.pedropathing.config.Modifier
import com.pedropathing.math.Pose
import com.pedropathing.paths.Path
import com.pedropathing.paths.curves.bezier.BezierCurve
import com.pedropathing.paths.interpolator.Interpolator

object Paths {

    val factory = PoseFactory.degrees()

    //region Poses

    //region Right Auto
    val rightStartPos = factory.of(56.03, 7.22, 180.0)

    val preGardenIntakePos = factory.of(9.0,15.5, -90.0)
    val postGardenIntakePos = factory.of(9.0, 12.0, -90.0)

    val rightAutoLeftShootPos = factory.of(60.70, 135.80, -90.0)
    //endregion

    //region Left Auto

    val leftStartPos = factory.of(61.7, 135.8, -90.0)

    val preParkPos = factory.of(11.0,135.79, -90.0)

    val parkPose = factory.of(11.0, 123.0, -90.0)

    //endregion

    //endregion


    fun rightStartToGarden() = curve( rightStartPos,
        factory.of(28.3, 26.1, 0.0),
        preGardenIntakePos)
        .heading(Interpolator.piecewise()
            .until(0.18, Interpolator.constant(rightStartPos.heading()))
            .until(0.81, Interpolator.linear(rightStartPos.heading(), preGardenIntakePos.heading()))
            .until(1.0, Interpolator.constant(preGardenIntakePos.heading())))

    fun intakeGarden() = line(preGardenIntakePos,
        postGardenIntakePos)
        .constant(preGardenIntakePos.heading())

    fun intakeGardenToLeftShoot() = curve(postGardenIntakePos,
        factory.of(10.1, 32.6, 0.0),
        factory.of(98.4, 0.0, 0.0),
        factory.of(48.4, 69.9, 0.0),
        rightAutoLeftShootPos
    ).heading(Interpolator.piecewise()
        .until(0.05, Interpolator.constant(postGardenIntakePos.heading()))
        .until(0.93, Interpolator.tangent.reverse())
        .until(1.0, Interpolator.linear(factory.of(0.0,0.0,-92.9), rightAutoLeftShootPos)))


    fun leftStartToPrePark() = curve(leftStartPos,
        factory.of(41.5, 113.5, 0.0),
        preParkPos
    ).heading(Interpolator.piecewise()
        .until(0.07, Interpolator.constant(leftStartPos))
        .until(0.53, Interpolator.tangent.reverse())
        .until(0.97, Interpolator.linear(factory.of(0.0,0.0,-3.027), preParkPos))
        .until(1.0, Interpolator.constant(preGardenIntakePos)))

    fun parkPath() = curve(preParkPos, parkPose).constant(parkPose)



    fun initialize(startPose: Pose) {
        if (GlobalVars.RED_ALLIANCE) {
            Allanite.follower.setPose(startPose)
        } else {
            factory.mirrorX(72.0).mirrorY(72.0)
            Allanite.follower.setPose(startPose)
        }
    }

}