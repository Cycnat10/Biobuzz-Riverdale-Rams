package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@Autonomous(name = "Auto", group = "LinearOpMode")
public class Auto extends LinearOpMode {
    private DcMotorEx Shooter;
    private DcMotorEx turret;
    private DcMotor intake;
    private DcMotor lf;
    private DcMotor rf;
    private DcMotor lr;
    private DcMotor rr;
    private DcMotor Transfer;

    @Override
    public void runOpMode() throws InterruptedException {
        //References to Electronics
        //Servos
        //Motors
        intake = hardwareMap.get(DcMotor.class, "intake");
        lf = hardwareMap.get(DcMotor.class, "leftfront");
        rf = hardwareMap.get(DcMotor.class, "rightfront");
        lr = hardwareMap.get(DcMotor.class, "leftback");
        rr = hardwareMap.get(DcMotor.class, "rightback");
        turret = hardwareMap.get(DcMotorEx.class, "turret");
        Shooter = hardwareMap.get(DcMotorEx.class, "Shooter");
        Transfer = hardwareMap.get(DcMotor.class, "Transfer");

        lf.setDirection(DcMotor.Direction.FORWARD);
        lr.setDirection(DcMotor.Direction.FORWARD);
        rf.setDirection(DcMotor.Direction.REVERSE);
        rr.setDirection(DcMotor.Direction.REVERSE);

        waitForStart();
            lf.setPower(0.5);
            lr.setPower(0.5);
            rf.setPower(0.5);
            rr.setPower(0.5);
            sleep(200);
            lf.setPower(0);
            lr.setPower(0);
            rf.setPower(0);
            rr.setPower(0);
    }

    }
