package org.firstinspires.ftc.teamcode.autos;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.resources.DriveTrain;
import org.firstinspires.ftc.teamcode.resources.Intake;
import org.firstinspires.ftc.teamcode.resources.Loaders;
import org.firstinspires.ftc.teamcode.resources.Shooter;

public class S2Auto extends LinearOpMode{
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
            if (e.seconds() <= .75) {
                d.fLeft.setPower(1);
                d.fRight.setPower(1);
                d.bLeft.setPower(1);
                d.bRight.setPower(1);
            }
            else if (e.seconds() <= 1) {
                d.fLeft.setPower(0);
                d.fRight.setPower(0);
                d.bLeft.setPower(0);
                d.bRight.setPower(0);
            }
            else if (e.seconds() <= 2) {
                s.wheels.setVelocity(1);
            }
            //commented out lines is the other option if the current one doesn't work
//            else if (e.seconds() <= 4.4) {
//                l.loader.setPower(1);
//            }
            //comment out below for other option
            else if (e.seconds() <= 2.49) {
                l.loader.setPower(1);
            }
            else if (e.seconds() <= 2.5) {
                l.loader.setPower(0);
            }
            else if (e.seconds() <= 2.52) {
                l.loader.setPower(-1);
            }
            else if (e.seconds() <= 2.53) {
                l.loader.setPower(0);
            }
            else if (e.seconds() <= 3.03) {
                l.loader.setPower(1);
            }
            else if (e.seconds() <= 3.04) {
                l.loader.setPower(0);
            }
            else if (e.seconds() <= 3.06) {
                l.loader.setPower(-1);
            }
            else if (e.seconds() <= 3.07) {
                l.loader.setPower(0);
            }
            else if (e.seconds() <= 3.57) {
                l.loader.setPower(1);
            }
            else if (e.seconds() <= 3.58) {
                l.loader.setPower(0);
            }
            else if (e.seconds() <= 3.6) {
                l.loader.setPower(-1);
            }
            else if (e.seconds() <= 3.61) {
                l.loader.setPower(0);
            }
            else if (e.seconds() <= 4.11) {
                l.loader.setPower(1);
            }
            //Comment out above for other
            else if (e.seconds() <= 4.5) {
                l.loader.setPower(0);
                s.wheels.setVelocity(0);
            }
            else if (e.seconds() <= 7) {
                d.fLeft.setPower(1);
                d.fRight.setPower(-1);
                d.bLeft.setPower(1);
                d.bRight.setPower(-1);
            }
            else if (e.seconds() <= 7.2) {
                d.fLeft.setPower(0);
                d.fRight.setPower(0);
                d.bLeft.setPower(0);
                d.bRight.setPower(0);
            }
            else if (e.seconds() <= 11.7) {
                d.fLeft.setPower(1);
                d.fRight.setPower(1);
                d.bLeft.setPower(1);
                d.bRight.setPower(1);
            }
            else if (e.seconds() <= 11.8) {
                d.fLeft.setPower(0);
                d.fRight.setPower(0);
                d.bLeft.setPower(0);
                d.bRight.setPower(0);
                break;
            }
        }
    }
}
