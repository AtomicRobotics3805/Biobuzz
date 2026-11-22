package org.firstinspires.ftc.teamcode.subsystems

import com.bylazar.configurables.annotations.Configurable
import com.qualcomm.robotcore.hardware.AnalogInput
import com.qualcomm.robotcore.hardware.PwmControl
import com.qualcomm.robotcore.util.RobotLog
import dev.nextftc.control.feedback.PIDCoefficients
import dev.nextftc.control.feedback.PIDController
import dev.nextftc.control.feedforward.SimpleFFCoefficients
import dev.nextftc.control.feedforward.SimpleFeedforward
import dev.nextftc.hardware.actuators.NextMotor
import dev.nextftc.hardware.actuators.NextServo
import dev.nextftc.robot.Mechanism
import dev.nextftc.units.Degrees
import dev.nextftc.units.degrees
import dev.nextftc.units.measuretypes.Angle
import dev.nextftc.units.rotations
import org.firstinspires.ftc.teamcode.GlobalVars
import org.firstinspires.ftc.teamcode.GlobalVars.AUTO_AIM
import org.firstinspires.ftc.teamcode.Logger

@Configurable
object Turret : Mechanism {

    val turretDegreesPerServoRange = 900.0

    @JvmField
    var targetPosition = 0.0.degrees
    @JvmField
    var turretPos = 0.0.degrees

    val servo = NextServo("turret")

    @JvmField var FFCoefficients = SimpleFFCoefficients(0.0005, 0.0, 0.055)
    @JvmField var PIDCoefficients = PIDCoefficients(0.006, 0.0, 0.018)


    init {
        servo.pwmRange = PwmControl.PwmRange(500.0, 2500.0)
    }

    override fun periodic() {
        turretPos = servo.position.turretServoToTurretAngle()

        targetPosition = if (AUTO_AIM) {
            GlobalVars.SHOOTER_AIM.turretAngleDeg.degrees
        } else {
            0.0.degrees
        }

        servo.position = targetPosition.turretAngleToTurretServo()

        Logger.addData("Turret pos", turretPos)
    }

    // Servo position (0.0 - 1.0) to turret angle
    fun Double.turretServoToTurretAngle(): Angle {
        return ((this - 0.5) * turretDegreesPerServoRange).degrees
    }

    // Turret angle to servo position (0.0 - 1.0)
    fun Angle.turretAngleToTurretServo(): Double {
        return 0.5 + this.into(Degrees) / turretDegreesPerServoRange
    }

}