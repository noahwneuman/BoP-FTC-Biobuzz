package org.firstinspires.ftc.teamcode.resources;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Loaders {
    public final DcMotor loader;
    public Loaders(HardwareMap hardwareMap){
        loader = hardwareMap.get(DcMotor.class,"loader");
        loader.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }
    public void loadUp(Gamepad gamepad1){
        double index = gamepad1.left_bumper ? -1d : 0d;
        loader.setPower(index);
    }

//    public void loadDown(Gamepad gamepad1){
//        double reverseIndex = gamepad1.right_bumper ? 1d : 0d;
//        loader.setPower(reverseIndex);
//    }
    public void autoLoad(double power){
        loader.setPower(power);
    }
}
