package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

// import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Drivetrain extends SubsystemBase{
  private SparkMax m_Motor;
  private SparkMaxConfig motorConfig;

  public Drivetrain() {
    m_Motor = new SparkMax(Constants.CANConstants.MOTOR_ID, MotorType.kBrushless);

    motorConfig = new SparkMaxConfig();

    motorConfig.inverted(true);

    m_Motor.configure(motorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // differentialDrive = new DifferentialDrive(m_Motor, null);
  }

  public void tankDrive(double speed){
    m_Motor.set(speed);
    // differentialDrive.tankDrive(leftSpeed, leftSpeed, false);
  }
  @Override
  public void periodic() {}
}
