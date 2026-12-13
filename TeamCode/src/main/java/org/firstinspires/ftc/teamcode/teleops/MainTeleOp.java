package org.firstinspires.ftc.teamcode.teleops;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.resources.DriveTrain;
import org.firstinspires.ftc.teamcode.resources.Intake;
import org.firstinspires.ftc.teamcode.resources.Loaders;
import org.firstinspires.ftc.teamcode.resources.Shooter;
@Deprecated
@TeleOp(name = "2026COMP")
/*
Noah, if you are seeing this comment, I only have one thing to say
Don't fix what isn't damn broken. And if you do, ask the driver first
Just cause it works in theory doesn't mean we all want to use it
 */
public class MainTeleOp extends OpMode {
    DriveTrain d;
    Shooter s;
    Loaders l;
    Intake i;
    @Override
    public void init() {
        d = new DriveTrain(hardwareMap);
        s = new Shooter(hardwareMap);
        l = new Loaders(hardwareMap);
        i = new Intake(hardwareMap);
    }

    @Override
    public void loop() {
        d.mecanum(gamepad1);
        s.powerUp(gamepad1);
        l.loadUp(gamepad1);
//        l.loadDown(gamepad1);
        i.update(gamepad1);
    }
}
