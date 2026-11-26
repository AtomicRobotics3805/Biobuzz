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

    /**
     * Creates a command that makes the follower follow a path and finish when the follower reaches the end of the path.
     *
     * @param path  the path to follow
     * @param speed the speed (as a percent of the max speed) to follow the path
     */
    fun runPath(path: Path, speed: Double = 1.0) = follow(robot.follower, path.with(Constants.foresightConfig.maxPathSpeed.at(speed)))


    /**
     * Creates a command that holds the given point. If no point is given, it holds the current point
     *
     * @param point the point to hold. If it is null, it holds the current point
     */
    fun holdPoint(point: Pose?) = instant {
        if (point != null) {
            robot.follower.hold(point)
        }  else {
            robot.follower.hold(robot.follower.pose() )
        }
    }


}