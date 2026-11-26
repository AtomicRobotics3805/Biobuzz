package org.firstinspires.ftc.teamcode

import com.pedropathing.follower.Follower
import dev.nextftc.robot.coroutine.command
import org.firstinspires.ftc.teamcode.pedro.DrivetrainCommands
import org.firstinspires.ftc.teamcode.subsystems.MechanismRoutines
import com.pedropathing.ivy.commands.Commands
import org.firstinspires.ftc.teamcode.subsystems.Intake
import org.firstinspires.ftc.teamcode.subsystems.Shooter
import org.firstinspires.ftc.teamcode.subsystems.Transfer

object AutoRoutines {

    @JvmField
    val leftAutoDelay = 0.0


    fun rightAuto() = command {
        await(MechanismRoutines.AutoShootVolley())
        await(DrivetrainCommands.runPath(Paths.rightStartToGarden()))
        await(MechanismRoutines.Intake())

        // Intake from garden, include eject extra balls
        await(DrivetrainCommands.runPath(Paths.intakeGarden(), 0.75)) //TODO
        wait(2.0) //TODO
        await(Intake.reverse())
        await(Transfer.slowIn())
        wait(1.0)
        await(Intake.stop())

        await(DrivetrainCommands.runPath(Paths.intakeGardenToLeftShoot()))
        await(MechanismRoutines.AutoShootVolley())
    }

    fun leftAuto() = command {
        wait(leftAutoDelay)
        await(MechanismRoutines.AutoShootVolley())
        await(DrivetrainCommands.runPath(Paths.leftStartToPrePark()))
        await(DrivetrainCommands.runPath(Paths.parkPath()))
    }
}