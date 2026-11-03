// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide
 * numerical or boolean constants. This class should not be used for any other
 * purpose. All constants should be declared globally (i.e. public static). Do
 * not put anything functional in this class.
 *
 * <p>
 * It is advised to statically import this class (or one of its inner classes)
 * wherever the constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static final class DriveConstants {
    // Motor controller IDs for drivetrain motors
    public static final int LEFT_FRONT_ROTATOR_ID = 17;
    public static final int LEFT_FRONT_MOVER_ID = 15;
    public static final int LEFT_REAR_ROTATOR_ID = 18;
    public static final int LEFT_REAR_MOVER_ID = 16;
    public static final int RIGHT_FRONT_ROTATOR_ID = 17;
    public static final int RIGHT_FRONT_MOVER_ID = 15;
    public static final int RIGHT_REAR_ROTATOR_ID = 18;
    public static final int RIGHT_REAR_MOVER_ID = 16;

    // Current limit for drivetrain motors. 60A is a reasonable maximum to reduce
    // likelihood of tripping breakers or damaging CIM motors
    public static final int DRIVE_MOTOR_CURRENT_LIMIT = 60;
  }

 

  public static final class OperatorConstants {
    // Port constants for driver and operator controllers. These should match the
    // values in the Joystick tab of the Driver Station software
    public static final int DRIVER_CONTROLLER_PORT = 0;
    public static final int OPERATOR_CONTROLLER_PORT = 1;

    // This value is multiplied by the joystick value when rotating the robot to
    // help avoid turning too fast and beign difficult to control
    public static final double DRIVE_SCALING = .7;
    //@ john eliot 
    //turned from 0.8 -> 0.6 for new driver ease
    public static final double ROTATION_SCALING = .6;

    //new variable for speedup
    public static double MOVEMENTACCELERATION = 0.05;
    public static double ROTATIONACCELERATION = 0.03;

    
  }
}