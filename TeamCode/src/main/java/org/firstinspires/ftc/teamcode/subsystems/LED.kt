package org.firstinspires.ftc.teamcode.subsystems

import dev.nextftc.hardware.actuators.NextRGBIndicator
import dev.nextftc.robot.Mechanism
import dev.nextftc.robot.coroutine.command
import dev.nextftc.units.inchesPerSecond
import org.firstinspires.ftc.robotcontroller.external.samples.ConceptScanServo
import org.firstinspires.ftc.teamcode.Allanite
import org.firstinspires.ftc.teamcode.GlobalVars
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

object LED : Mechanism {

    val led = NextRGBIndicator("LED")

    var flashing = false

    init {
        led.setBrightness(1.0)
        led.setColor(NextRGBIndicator.Color.WHITE)
    }

    fun setColor(color: NextRGBIndicator.Color) = command {
        led.setColor(color)
    }

    fun flash(color: NextRGBIndicator.Color) = command {
        while (true) {
            await(setColor(color))
            wait(0.2)
            await(setColor(NextRGBIndicator.Color.OFF))
            wait(0.2)
        }
    }

    fun cycleColors() {
        while (true) {
            led.position += 0.01
            if (led.position >= 0.722) {
                led.position = 0.27733334
            }
        }
    }

    override fun periodic() {

        if (!flashing) {
            if (Allanite.follower.velocity().vx.inchesPerSecond >= 10.0.inchesPerSecond || Allanite.follower.velocity().vy.inchesPerSecond >= 10.0.inchesPerSecond || Allanite.follower.velocity().omega.inchesPerSecond >= 10.0.inchesPerSecond) {
                setColor(NextRGBIndicator.Color.RED)
            } else {
                setColor(NextRGBIndicator.Color.GREEN)
            }
        }
        if ((System.currentTimeMillis() - GlobalVars.OPMODE_START_TIME).milliseconds >= 105.seconds && !flashing) {
//            flash(NextRGBIndicator.Color.RED).schedule()
        }
    }


}