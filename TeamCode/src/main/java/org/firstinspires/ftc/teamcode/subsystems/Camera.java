package org.firstinspires.ftc.teamcode.subsystems;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.teamcode.Util.UniConstants.LimeLight;
import com.qualcomm.hardware.limelightvision.Limelight3A;


public class Camera {
    Limelight3A camera = hardwareMap.get(Limelight3A.class, LimeLight);
}
