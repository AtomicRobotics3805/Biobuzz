package org.firstinspires.ftc.teamcode.pedro


import com.pedropathing.math.Pose
import com.pedropathing.paths.Path
import org.firstinspires.ftc.teamcode.Allanite
import com.pedropathing.ivy.pedro.PedroCommands.follow
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain.instant

object DrivetrainCommands {
    private lateinit var robot: Allanite

    fun initCommands(robot: Allanite) {
        DrivetrainCommands.robot = robot
    }

    fun runPath(path: Path, speed: Double = 1.0) = follow(robot.follower, path.with(Constants.foresightConfig.maxPathSpeed.at(speed)))

    fun holdPoint(point: Pose) = instant {
        robot.follower.hold(point)
    }


}