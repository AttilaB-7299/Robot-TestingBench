package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.Drivetrain;

public class Drive extends Command{
  private Drivetrain m_Drivetrain;
  private CommandXboxController m_XboxController;

  public Drive(Drivetrain m_Drivetrain, CommandXboxController m_XboxController){
    this.m_Drivetrain = m_Drivetrain;
    this.m_XboxController = m_XboxController;
    addRequirements(m_Drivetrain);
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    double speed = m_XboxController.getLeftY();
    // double rightSpeed = 0;//m_XboxController.getRightY();

    m_Drivetrain.tankDrive(speed);
  }

  @Override
  public void end(boolean interrupted){}

  @Override
  public boolean isFinished() {
    return false;
  }
}
