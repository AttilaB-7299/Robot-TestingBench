// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.handlers.Manager;
import frc.robot.handlers.Manager.ManagerStates;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

public class RobotContainer {
  private CommandXboxController controller = OI.driverController;
  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    // Manager.getInstance().setDefaultCommand(new Drive(S_TestBench.getInstance(), OI.driverController));
    // Manager.getInstance().setState(OI.driverController.a(), ManagerStates.DRIVE);
    Manager.getInstance().setState(controller.b(), ManagerStates.STOPPED);
    Manager.getInstance().setState(controller.a(), ManagerStates.DRIVE);
    Manager.getInstance().setState(controller.y(), ManagerStates.IDLE);
    // Manager.getInstance().bindState(OI.driverController.a(), ManagerStates.DRIVE, ManagerStates.IDLE);
    // Manager.getInstance().bindState(OI.driverController.a(), ManagerStates.DRIVE, ManagerStates.IDLE);

    // Manager.getInstance().bindState(OI.driverController.b(), ManagerStates.IDLE, ManagerStates.IDLE);
  }


  public Command getAutonomousCommand() {
    return Commands.print("no command configured");
  }
}
