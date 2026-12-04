package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.S_TestBench;

public class TurnRight extends Command{
  private S_TestBench m_DriveTrain;

  public TurnRight(S_TestBench m_Drivetrain){
    this.m_DriveTrain = m_Drivetrain;
  }

  @Override
  public void initialize(){}

  @Override
  public void execute() {
    m_DriveTrain.Drive(-1);
  }

  @Override
  public void end(boolean interrupted) {}

  @Override
  public boolean isFinished() {
    return false;
  }
}
