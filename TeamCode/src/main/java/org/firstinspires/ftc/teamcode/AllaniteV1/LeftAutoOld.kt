//package org.firstinspires.ftc.teamcode.AllaniteV1
//
//import dev.nextftc.robot.opmode.NextAutonomous
//import dev.nextftc.robot.opmode.NextOpMode
//import org.firstinspires.ftc.teamcode.Allanite
//import org.firstinspires.ftc.teamcode.AutoRoutines
//import org.firstinspires.ftc.teamcode.Logger
//
//@NextAutonomous("Left Auto", preselectTeleop = "TeleOp")
//class LeftAutoOld(val robot: Allanite) : NextOpMode(robot) {
//
//    override fun start() {
//        Allanite.globalOnStart()
//        Logger.setTelemetry(telemetry)
//        AutoRoutines.leftAuto().schedule()
//    }
//
//    override fun end() {
//    }
//}