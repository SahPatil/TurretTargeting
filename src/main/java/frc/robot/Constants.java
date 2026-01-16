// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public static final class TurretConstants {
      public static final int kTurretMotorId = 1;
      public static final int kTargetTagId = 2; 
      public static final String kCameraName = "turretcam";

      // PID Gains for Degrees -> Motor Power
      // Start very small (0.01) and increase until it moves smoothly
      public static final double kP = 0.02; 
      public static final double kI = 0.0;
      public static final double kD = 0.001;

      // Tolerance: Stop moving if we are within 0.5 degrees of center
      public static final double kToleranceDegrees = 0.5;
      
      // Max speed for the turret (0.0 to 1.0) to prevent it from going crazy
      public static final double kMaxOutput = 0.4;
  }

}
