package org.firstinspires.ftc.teamcode.subsystems

import com.pedropathing.drivetrain.DrivePowers
import com.pedropathing.follower.ManualDrive
import com.pedropathing.ivy.Command
import com.pedropathing.ivy.commands.Commands
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot
import com.qualcomm.robotcore.hardware.Gamepad
import com.qualcomm.robotcore.hardware.IMU
import dev.nextftc.hardware.actuators.NextMotor
import dev.nextftc.hardware.sensors.NextDigitalSensor
import dev.nextftc.hardware.sensors.NextIMU
import dev.nextftc.robot.Mechanism
import dev.nextftc.robot.triggers.CommandGamepad
import org.firstinspires.ftc.teamcode.Allanite
import kotlin.math.*


object Drivetrain : Mechanism {

    init {

    }

    fun mecanumDriveFieldCentric(
        gamepad: Gamepad
    ): Command = Commands.infinite {

        val y = -gamepad.left_stick_y // Remember, Y stick value is reversed
        val x = gamepad.left_stick_x
        val rx = gamepad.right_stick_x
        val botHeading = Allanite.follower.pose().heading()
//        // Rotate the movement direction counter to the bot's rotation
//        var rotX: Double = x * cos(-botHeading) - y * sin(-botHeading)
//        val rotY: Double = x * sin(-botHeading) + y * cos(-botHeading)
//
//
//
//        // Denominator is the largest motor power (absolute value) or 1
//        // This ensures all the powers maintain the same ratio,
//        // but only if at least one is out of the range [-1, 1]
//        val denominator: Double = (abs(rotY) + abs(rotX) + abs(rx)).coerceAtLeast(1.0)
//        val frontLeftPower: Double = (rotY + rotX + rx) / denominator
//        val backLeftPower: Double = (rotY - rotX + rx) / denominator
//        val frontRightPower: Double = (rotY - rotX - rx) / denominator
//        val backRightPower: Double = (rotY + rotX - rx) / denominator
//
//        frontLeft.throttle = (frontLeftPower)
//        backLeft.throttle = (backLeftPower)
//        frontRight.throttle = (frontRightPower)
//        backRight.throttle = (backRightPower)

        ManualDrive.fieldCentric(y.toDouble(), x.toDouble(), rx.toDouble(), botHeading)
    }
}