package org.firstinspires.ftc.teamcode.resources;

import static java.lang.Math.max;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {
    private final DcMotorEx wheels;
    double MAX_RPM = 1200;
    public Shooter(HardwareMap hardwareMap){
        wheels = hardwareMap.get(DcMotorEx.class, "fWheels");
        wheels.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }
    public void activate(double power){
        wheels.setVelocity(power * MAX_RPM);
        //USE FOR AUTONOMOUS ONLY
    }
    public void powerUp(Gamepad gamepad1){
        wheels.setVelocity(max((gamepad1.right_trigger*MAX_RPM),200));
    }

}
