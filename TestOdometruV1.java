package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Test Odometre stefan sugatoarea ", group = "Diagnostic")
public class TestOdometruV1 extends LinearOpMode {

// adb connect 192.168.43.1:5555

    private DcMotor odomLeft, odomRight, odomStrafe;


    private static final double TICKS_PER_REV = 2000.0;
    private static final double WHEEL_DIAMETER_MM = 32.0;
    private static final double MM_PER_TICK = (Math.PI * WHEEL_DIAMETER_MM) / TICKS_PER_REV;

    @Override
    public void runOpMode() {

        odomLeft   = hardwareMap.get(DcMotor.class, "fl");
        odomRight  = hardwareMap.get(DcMotor.class, "fr");
        odomStrafe = hardwareMap.get(DcMotor.class, "bl");


        resetEncoders();

        telemetry.addLine("GATA DE TEST! Apasa PLAY, apoi invarte fiecare roata cu mana.");
        telemetry.addLine("Apasa butonul A pe gamepad ca sa resetezi valorile la 0.");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.a) {
                resetEncoders();
            }

            int leftTicks   = odomLeft.getCurrentPosition();
            int rightTicks  = odomRight.getCurrentPosition();
            int strafeTicks = odomStrafe.getCurrentPosition();

            double leftCm   = (leftTicks * MM_PER_TICK) / 10.0;
            double rightCm  = (rightTicks * MM_PER_TICK) / 10.0;
            double strafeCm = (strafeTicks * MM_PER_TICK) / 10.0;

            telemetry.addLine("=== STARE ODOMETRE (Apasa A pt Reset) ===");
            telemetry.addData("1. STANGA (fl)",  "%d ticks  (%.1f cm)", leftTicks, leftCm);
            telemetry.addData("2. DREAPTA (fr)", "%d ticks  (%.1f cm)", rightTicks, rightCm);
            telemetry.addData("3. STRAFE (bl)",  "%d ticks  (%.1f cm)", strafeTicks, strafeCm);
            telemetry.update();
        }
    }

    private void resetEncoders() {
        odomLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        odomRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        odomStrafe.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        odomLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        odomRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        odomStrafe.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }
}
