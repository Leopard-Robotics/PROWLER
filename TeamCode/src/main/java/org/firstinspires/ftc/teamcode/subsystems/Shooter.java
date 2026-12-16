package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;

public class Shooter {
    /** Flywheel power as tuned at NOMINAL_VOLTAGE. */
    public static final double SHOOT_POWER = 0.8;
    /** Battery voltage SHOOT_POWER is tuned at. Power gets scaled to match this. */
    public static final double NOMINAL_VOLTAGE = 12.5;

    private final DcMotor ls, rs;
    private final VoltageSensor battery;

    public Shooter(HardwareMap hardwareMap) {
        ls = hardwareMap.get(DcMotor.class, "ls");
        rs = hardwareMap.get(DcMotor.class, "rs");
        battery = hardwareMap.voltageSensor.iterator().next();

        ls.setDirection(DcMotorSimple.Direction.FORWARD);
        rs.setDirection(DcMotorSimple.Direction.REVERSE);

        // Let the flywheels coast down instead of slamming to a stop
        ls.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        rs.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    /** Runs the flywheel at SHOOT_POWER, scaled for battery voltage. Call every loop. */
    public void shoot() {
        double power = Math.min(1.0, SHOOT_POWER * NOMINAL_VOLTAGE / battery.getVoltage());
        ls.setPower(power);
        rs.setPower(power);
    }

    public void stop() {
        ls.setPower(0);
        rs.setPower(0);
    }
}
