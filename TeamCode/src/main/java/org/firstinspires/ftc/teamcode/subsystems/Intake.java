package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    private final DcMotor li, ri;

    public Intake(HardwareMap hardwareMap) {
        li = hardwareMap.get(DcMotor.class, "li");
        ri = hardwareMap.get(DcMotor.class, "ri");

        li.setDirection(DcMotorSimple.Direction.FORWARD);
        ri.setDirection(DcMotorSimple.Direction.REVERSE);

        li.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        ri.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    /** Positive = intake balls in, negative = spit balls out. */
    public void setPower(double power) {
        li.setPower(power);
        ri.setPower(power);
    }

    public void in() {
        setPower(1);
    }

    public void stop() {
        setPower(0);
    }
}
