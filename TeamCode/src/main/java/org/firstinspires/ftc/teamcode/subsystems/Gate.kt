package org.firstinspires.ftc.teamcode.subsystems

import com.bylazar.configurables.annotations.Configurable
import com.qualcomm.robotcore.util.RobotLog
import dev.nextftc.hardware.actuators.NextServo
import dev.nextftc.robot.Mechanism
import org.firstinspires.ftc.teamcode.Allanite

@Configurable
object Gate : Mechanism {
    val servo = NextServo("gate")

    @JvmField
    var closePos = 0.22
    @JvmField
    var openPos = 0.3


    fun open() = instant { servo.position = openPos }
    fun close() = instant { servo.position = closePos }


    override fun periodic() {
        Allanite.telemetry.addData(
            "Gate Pos: ", if (servo.position == openPos) {
                "open"
            } else {
                "closed"
            }
        )
    }
}