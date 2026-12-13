package org.firstinspires.ftc.teamcode.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.resources.DriveTrain;

@Autonomous(name = "Scrim Auto")
public class ScrimBareMin extends LinearOpMode {
    DriveTrain d;
    ElapsedTime e;

    @Override
    public void runOpMode() throws InterruptedException {
        d = new DriveTrain(hardwareMap);
        e = new ElapsedTime();
        waitForStart();
        e.reset();
        while (true) {
            if (e.seconds() <= 0.35) {
                d.autoPowers(0.75, 0.75, 0.75, 0.75);
            }
            else if(e.seconds() <=0.45){
                d.autoPowers(0,0,0,0);
            }
            else if (e.seconds() <= 0.6) {
                d.autoPowers(-0.75, 0.75, 0.75, -0.75);
            } else {
                d.autoPowers(0,0,0,0);
                telemetry.addLine("Program Complete!");
                break;
            }

        }
    }
}