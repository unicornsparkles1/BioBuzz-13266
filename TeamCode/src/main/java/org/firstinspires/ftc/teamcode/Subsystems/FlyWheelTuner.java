/*
package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@TeleOp
public class FlyWheelTuner extends OpMode {
   public DcMotorEx flywheelMotor;


   public double highVelocity =1500;
   public double lowVelocity = 900;

   double curTargetVelocity = highVelocity;

   double F = 0;
   double P = 0;

   double[] stepSizes = {10.0, 1.0, 0.1, 0.001, 0.0001};

   int stepIndex = 1;

    @Override
    public void init ()  {
        flywheelMotor = hardwareMap.get(DcMotorEx.class,"motor");
        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheelMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        telemetry.addData(lineCaption:"Init complete");
    }


   @Override
   public void loop ()  {
        // get all our gamepad commands
       // set target velocity
       // update telemetry

       if (gamepad1.yWasPressed()) {
           if (curTargetVelocity) = highVelocity){
               curTargetVelocity = lowVelocity;
               }
           else { curTargetVelocity = highVelocity;
           }

           if (gamepad1.bWasPressed()) {
               stepIndex = (stepIndex + 1)% stepSizes.length;
           }

           if (gamepad1.dpadLeftWasPressed()) {
               F += stepSizes[stepIndex];
           }

           if (gamepad1.dpadLeftWasPressed()) {
               F -= stepSizes[stepIndex];
           }
           if (gamepad1.dpadRightWasPressed()) {
                   F += stepSizes[stepIndex];
               }
       }
               if (gamepad1.dpadRightWasPressed()) {
                   F -= stepSizes[stepIndex];
       }

               if (gamepad1.dpadDownWasPressed()) {
                   P += stepSizes[stepIndex];

               }

               if (gamepad1.dpadDownWasPressed()) {
                   P -= stepSizes[stepIndex];
               }


               }
             // set new PIDF coefficients
             PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
             flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

             // set velocity
             flywheelMotor.setVelocity(curTargetVelocity);

             double curVelocity = flywheelMotor.getVelocity();
             double error = curTargetVelocity - curVelocity;

            telemetry.addData (caption: "Target Velocity", curTargetVelocity);
            telemetry.addData(caption: "Current Velocity", format: "%.2f", curVelocity);
            telemetry.addData(caption: "Error", format: "%.2f", error);
            telemetry.addLine(lineCaption: "--------------------------");
            telemetry.addData(caption: "Tuning P", format: "%.4f (D-Pad U/D)", P);
            telemetry.addData(caption: "Tuning F", format: "%.4f (D-Pad L/R)", F);
            telemetry.addData(caption: "Step Size", format: "%.4f (B Button)", stepSizes[stepIndex]);
    }
}





*/
