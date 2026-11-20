package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Drivetrain;

public class TurnRight extends Command{
  private Drivetrain m_DriveTrain;

  public TurnRight(Drivetrain m_Drivetrain){
    this.m_DriveTrain = m_Drivetrain;
  }

  @Override
  public void initialize(){}

  @Override
  public void execute() {
    m_DriveTrain.tankDrive(-1);
  }

  @Override
  public void end(boolean interrupted) {}

  @Override
  public boolean isFinished() {
    return false;
  }
}
