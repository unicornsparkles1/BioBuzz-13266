package org.firstinspires.ftc.teamcode.PedroPathing;

import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.revhub.localizers.TwoWheelLocalizer;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;

import org.firstinspires.ftc.teamcode.PedroPathing.procedures.ForesightTuner;
import org.firstinspires.ftc.teamcode.PedroPathing.procedures.MecanumTuner;
import org.firstinspires.ftc.teamcode.PedroPathing.procedures.Tests;
import org.firstinspires.ftc.teamcode.PedroPathing.procedures.TwoWheelTuner;

public class Tuning {
    @Tuner
    public static Procedure mecanumTuner() {
        return new MecanumTuner();

    }//mkinjnj
    @Tuner
    public static Procedure foresightTuner() {
        return new ForesightTuner((hardwareMap) -> new TwoWheelLocalizer(hardwareMap, Constants.localizerConfig), (hardwareMap) -> new Mecanum(hardwareMap, Constants.drivetrainConfig));
    }
    @Tuner
    public static Procedure twoWheelTunner() {
        return new TwoWheelTuner();
    }
}

