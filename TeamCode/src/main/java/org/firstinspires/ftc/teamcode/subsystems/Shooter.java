package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {
    public static final double SHOOT_POWER = 0.8;

    private final DcMotor ls, rs;

    public Shooter(HardwareMap hardwareMap) {
        ls = hardwareMap.get(DcMotor.class, "ls");
        rs = hardwareMap.get(DcMotor.class, "rs");

        ls.setDirection(DcMotorSimple.Direction.FORWARD);
        rs.setDirection(DcMotorSimple.Direction.REVERSE);

        // Let the flywheels coast down instead of slamming to a stop
        ls.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        rs.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    public void shoot() {
        ls.setPower(SHOOT_POWER);
        rs.setPower(SHOOT_POWER);
    }

    public void stop() {
        ls.setPower(0);
        rs.setPower(0);
    }
}
