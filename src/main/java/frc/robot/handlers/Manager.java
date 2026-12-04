package frc.robot.handlers;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.handlers.TestBench.TestStates;
import frc.robot.subsystems.S_TestBench;

public class Manager extends SubsystemBase implements CheckableSubsystem, StateSubsystem {
  private boolean initialized = false, status = false;

  private static Manager m_Manager;

  private ManagerStates desiredState, currentState = ManagerStates.IDLE;

  private S_TestBench testBench = S_TestBench.getInstance();

  private Manager(){
    TestBench.getInstance();

    initialized = testBench.getInitialized();
  }
  public static Manager getInstance(){
    if (m_Manager == null){
      m_Manager = new Manager();
    }
    return m_Manager;
  }
  @Override
  public void stop() {
    testBench.stop();
  }
  @Override
  public boolean getInitialized() {
    return initialized;
  }
  @Override
  public boolean checkSubsystem() {
    status = testBench.checkSubsystem();
    return status;
  }
  @Override
  public void setDesiredState(State currState) {
    if (desiredState != currState) {
      desiredState = (ManagerStates) currState;
      handleStateTransition();
    }
  }
  @Override
  public void handleStateTransition(){
    switch (desiredState){
      case IDLE:
        TestBench.getInstance().setDesiredState(TestStates.IDLE);
        break;
      case FORWARD:
        break;
      case BACKWARD:
        break;
      case DRIVE:
        TestBench.getInstance().setDesiredState(TestStates.DRIVE);
        break;
      case STOPPED:
        TestBench.getInstance().setDesiredState(TestStates.STOPPED);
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
        break;
      case STOPPED:
        break;
      default:
        break;
    }
  }

  @Override
  public void periodic() {
    update();
  }
  public Trigger bindState(Trigger button, ManagerStates onTrue, ManagerStates onFalse){
    return button
      .onTrue(new InstantCommand(() -> setDesiredState(onTrue), this))
      .onFalse(new InstantCommand(() -> setDesiredState(onFalse), this));
  }
  public Trigger setState(Trigger button, ManagerStates onPress){
    return button
      .onTrue(new InstantCommand(()-> setDesiredState(onPress)));
  }
  public enum ManagerStates implements State {
    IDLE,
    FORWARD,
    BACKWARD,
    DRIVE,
    STOPPED
  }
}
