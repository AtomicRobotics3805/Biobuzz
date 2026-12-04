package org.firstinspires.ftc.teamcode.subsystems

import dev.nextftc.robot.coroutine.command
import dev.nextftc.units.RotationsPerMinute

object MechanismRoutines {

    fun Intake() = command {
        await(Intake.start())
        await(Transfer.start())
    }

    fun StopIntake() = command {
        await(Intake.stop())
        await(Transfer.stop())
    }

    fun BeginShoot() = command {
        await(Shooter.start())
        await(Shooter.waitUntilWithinRange())
        await(Gate.open())
        wait(0.2)
        await(Transfer.slowIn())
    }

    fun EndShoot() = command {
        await(Transfer.stop())
        await(Gate.close())
        await(Shooter.stop())
    }

    fun AutoShootVolley() = command {
        await(Shooter.start())
        await(Shooter.waitUntilWithinRange())
        await(Transfer.start())
        wait(3.0) //TODO
        await(Transfer.slowIn())
        await(Gate.open())
        wait(2.0)
        await(Gate.close())
    }.requiring(Shooter, Transfer, Gate)
}