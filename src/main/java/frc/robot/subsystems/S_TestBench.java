package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.handlers.CheckableSubsystem;
import frc.utils.Utils;

public class S_TestBench extends SubsystemBase implements CheckableSubsystem{
  private SparkMax m_Motor;
  private SparkMaxConfig motorConfig;
  private static S_TestBench testBench;

  private boolean initialized = false, status = false;
  public S_TestBench() {
    m_Motor = new SparkMax(Constants.CANConstants.MOTOR_ID, MotorType.kBrushless);
    motorConfig = new SparkMaxConfig();
    motorConfig.inverted(true);
    m_Motor.configure(motorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    initialized = true;
  }

  public static S_TestBench getInstance() {
    if (testBench == null){
      testBench = new S_TestBench();
    }
    return testBench;
  }
  public void set(double speed){
    m_Motor.set(Utils.normalize(speed));
    System.out.println("SPEED IS "+ speed);
  }
  public void Drive(double speed){
    set(speed);
    // m_Motor.set(Utils.normalize(speed));
    // m_Motor.set(0.5);
    // System.out.println("SPEED IS " + speed);
  }

  @Override
  public void stop() {
    m_Motor.stopMotor();
  }

  @Override
  public boolean getInitialized() {
    return initialized;
  }

  public boolean checkSubsystem() {
    status = getInitialized();
    status &= !m_Motor.hasActiveFault();
    return status;
  }
}
