// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.commands.Drive;
// import frc.robot.commands.TurnLeft;
// import frc.robot.commands.TurnRight;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.Drivetrain;

public class RobotContainer {
  private final static CommandXboxController m_XboxController = new CommandXboxController(0);
  private final static Drivetrain m_Drivetrain = new Drivetrain();

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    m_Drivetrain.setDefaultCommand(new Drive(m_Drivetrain, m_XboxController));
    // m_XboxController.a().whileTrue(new TurnLeft(m_Drivetrain));
    // m_XboxController.y().whileTrue(new TurnRight(m_Drivetrain));
  }


  public Command getAutonomousCommand() {
    return Commands.print("no command configured");
  }
}
