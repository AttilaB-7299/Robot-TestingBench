package frc.robot.handlers;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.OI;
import frc.robot.subsystems.S_TestBench;

public class TestBench extends SubsystemBase implements StateSubsystem {
  private TestStates desiredState, currentState = TestStates.IDLE;

  private S_TestBench testBench = S_TestBench.getInstance();

  private static TestBench m_TestBench;

  private TestBench(){}

  public static TestBench getInstance() {
    if (m_TestBench == null){
      m_TestBench = new TestBench();
      System.out.println("NEW TESTBENCH CREATED!");
    }
    return m_TestBench;
  }
  @Override
  public void setDesiredState(State state) {
    if (state != desiredState){
      desiredState = (TestStates) state;
      handleStateTransition();
    }
  }

  @Override
  public void handleStateTransition() {
    switch (desiredState) {
      case IDLE:
        break;
      case FORWARD:
        break;
      case BACKWARD:
        break;
      case DRIVE:
        System.out.println("TESTBENCH HANDLER IN DRIVE");
        break;
      case STOPPED:
        testBench.stop();
        break;
      default:
        break;
    }

    currentState = desiredState;
  }
  @Override
  public void update() {
    switch (currentState) {
      case IDLE:
        break;
      case FORWARD:
        break;
      case BACKWARD:
        break;
      case DRIVE:
        System.out.println("DRVING(MANAGER)");
        testBench.Drive(OI.driverController.getLeftY());
        System.out.println("DRIVING AT " + OI.getDriveLeftY() + " SPEED");
        break;
      case STOPPED:
        break;
      default:
        break;
    }
    if (!testBench.checkSubsystem()){
      setDesiredState(TestStates.BROKEN);
    }
    System.out.println("CURRENT STATE "+ currentState);
  }
  @Override
  public void periodic() {
    update();
  }

  public TestStates getState(){
    return currentState;
  }

  public enum TestStates implements State {
    IDLE,
    FORWARD,
    BACKWARD,
    BROKEN,
    DRIVE,
    STOPPED
  }
}
