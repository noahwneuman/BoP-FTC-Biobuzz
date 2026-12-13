package org.firstinspires.ftc.teamcode.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.resources.DriveTrain;
import org.firstinspires.ftc.teamcode.resources.Intake;
import org.firstinspires.ftc.teamcode.resources.Loaders;
import org.firstinspires.ftc.teamcode.resources.Shooter;

@Autonomous
public class JustShoot extends LinearOpMode {
    DriveTrain d; //20in per sec
    ElapsedTime e;
    Shooter s;
    Loaders l; //22in per sec
    Intake i;

    @Override
    public void runOpMode() throws InterruptedException {
        waitForStart();
        d = new DriveTrain(hardwareMap);
        e = new ElapsedTime();
        s = new Shooter(hardwareMap);
        l = new Loaders(hardwareMap);
        i = new Intake(hardwareMap);
        e.reset();
        while (true) {
            if (e.seconds() <= 5) {
                s.wheels.setVelocity(1200);
            }
//            commented out lines is the other option if the current one doesn't work
            else if (e.seconds() <= 9.9) {
                l.loader.setPower(-1);
            }
            //comment out below for other option
//            else if (e.seconds() <= 2.49) {
//                l.loader.setPower(-1);
//            }
//            else if (e.seconds() <= 2.5) {
//                l.loader.setPower(0);
//            }
//            else if (e.seconds() <= 2.52) {
//                l.loader.setPower(1);
//            }
//            else if (e.seconds() <= 2.53) {
//                l.loader.setPower(0);
//            }
//            else if (e.seconds() <= 3.03) {
//                l.loader.setPower(-1);
//            }
//            else if (e.seconds() <= 3.04) {
//                l.loader.setPower(0);
//            }
//            else if (e.seconds() <= 3.06) {
//                l.loader.setPower(1);
//            }
//            else if (e.seconds() <= 3.07) {
//                l.loader.setPower(0);
//            }
//            else if (e.seconds() <= 3.57) {
//                l.loader.setPower(-1);
//            }
//            else if (e.seconds() <= 3.58) {
//                l.loader.setPower(0);
//            }
//            else if (e.seconds() <= 3.6) {
//                l.loader.setPower(1);
//            }
//            else if (e.seconds() <= 3.61) {
//                l.loader.setPower(0);
//            }
//            else if (e.seconds() <= 4.11) {
//                l.loader.setPower(-1);
//            }
            //Comment out above for other
            else if (e.seconds() <= 10) {
                l.loader.setPower(0);
                s.wheels.setVelocity(0);
                break;
            }
        }
    }
}
