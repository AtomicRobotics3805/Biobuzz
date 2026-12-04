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
import org.firstinspires.ftc.teamcode.Allanite
import org.firstinspires.ftc.teamcode.GlobalVars
import org.firstinspires.ftc.teamcode.GlobalVars.AUTO_AIM

@Configurable
object Turret : Mechanism {

    val turretDegreesPerServoRange = 900.0

    @JvmField
    var targetPosition = 0.0.degrees
    @JvmField
    var turretPos = 0.0.degrees

    @JvmField
    var turretOffset = 100.0.degrees

    val servo = NextServo("turret")

    init {
        servo.pwmRange = PwmControl.PwmRange(500.0, 2500.0)
    }

    override fun periodic() {
        turretPos = servo.position.turretServoToTurretAngle()

        if (AUTO_AIM) {
            targetPosition = GlobalVars.SHOOTER_AIM.turretAngleDeg.degrees
        }

        servo.position = targetPosition.turretAngleToTurretServo()

        Allanite.telemetry.addData("Turret pos", turretPos)
    }

    // Servo position (0.0 - 1.0) to turret angle
    fun Double.turretServoToTurretAngle(): Angle {
        return ((this - 0.5) * turretDegreesPerServoRange).degrees - turretOffset
    }

    // Turret angle to servo position (0.0 - 1.0)
    fun Angle.turretAngleToTurretServo(): Double {
        return (0.5 + (this.into(Degrees) + turretOffset.into(Degrees))/ turretDegreesPerServoRange).coerceIn(0.0, 1.0)
    }

}