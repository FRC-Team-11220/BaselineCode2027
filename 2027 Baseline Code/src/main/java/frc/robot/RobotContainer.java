package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.SwerveSubsystem;
import yams.mechanisms.swerve.utility.SwerveInputStream;

public class RobotContainer
{
  private final SwerveSubsystem swerve = new SwerveSubsystem();
  private final CommandXboxController driverXbox = new CommandXboxController(0);

  public RobotContainer()
  {
    SwerveInputStream driveAngularVelocity = swerve.getAngularVelocityStream(
            () -> -driverXbox.getLeftY(),
            () -> -driverXbox.getLeftX(),
            () -> -driverXbox.getRightX())
        .withDeadband(0.05)
        .withScaleTranslation(0.8)
        .withAllianceRelativeControl();

    swerve.setDefaultCommand(swerve.driveFieldRelative(driveAngularVelocity));

    configureBindings();
  }

  private void configureBindings()
  {
    driverXbox.start().onTrue(swerve.zeroGyro());
  }

  public Command getAutonomousCommand()
  {
    return Commands.none();
  }
}