package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Drivetrain {
    private final DcMotor fl, fr, bl, br;

    public Drivetrain(HardwareMap hardwareMap) {
        fl = hardwareMap.get(DcMotor.class, "fl");
        fr = hardwareMap.get(DcMotor.class, "fr");
        bl = hardwareMap.get(DcMotor.class, "bl");
        br = hardwareMap.get(DcMotor.class, "br");

        fl.setDirection(DcMotorSimple.Direction.REVERSE);
        bl.setDirection(DcMotorSimple.Direction.REVERSE);
        fr.setDirection(DcMotorSimple.Direction.FORWARD);
        br.setDirection(DcMotorSimple.Direction.FORWARD);

        for (DcMotor motor : new DcMotor[]{fl, fr, bl, br}) {
            motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }
    }

    /**
     * Robot-centric mecanum drive.
     *
     * @param y     forward/backward (positive = forward)
     * @param x     strafe (positive = right)
     * @param turn  rotation (positive = clockwise)
     */
    public void drive(double y, double x, double turn) {
        x *= 1.1; // counteract imperfect strafing

        double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(turn), 1);
        fl.setPower((y + x + turn) / denominator);
        bl.setPower((y - x + turn) / denominator);
        fr.setPower((y - x - turn) / denominator);
        br.setPower((y + x - turn) / denominator);
    }
}
