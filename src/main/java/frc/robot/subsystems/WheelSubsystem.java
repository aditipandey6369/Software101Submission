// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;


import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

public class WheelSubsystem extends SubsystemBase {
  private final TalonFX m_WheelMotor = new TalonFX(1);
  private final VelocityVoltage request = new VelocityVoltage(0);
  /** Creates a new ExampleSubsystem. */
  public WheelSubsystem() {}
   TalonFXConfiguration cfg = new TalonFXConfiguration();
   cfg.Slot0.kS = Constants.WHEEL_KS;
   cfg.Slot0.kV = Constants.WHEEL_KV;
   cfg.Slot0.kA = Constants.WHEEL_KA;
   wheelMotor.getConfigurator().apply(cfg);
   config.CurrentLimits.StatorCurrentLimitEnable = true;
   config.CurrentLimits.SupplyCurrentLimitEnable = true;
  config.CurrentLimits.StatorSupplyCurrentLimit = 80;
  config.CurrentLimits.SupplyCurrentLimit = 60;
  config.Feedback.SensorToMechanismRatio = Constants.WHEEL_GEAR_RATIO;
  m_wheelMotor.getConfigurator().apply(config);
  /**
   * Example command factory method.
   *
   * @return a command
   */
  public Command exampleMethodCommand() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          /* one-time action goes here */
        });
  }

  /**
   * An example method querying a boolean state of the subsystem (for example, a digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */
  public boolean exampleCondition() {
    // Query some boolean state, such as a digital sensor.
    return false;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }

  public void setWheelVelocity(double velocity){
    m_wheelMotor.setControl(request.withVelocity(velocity));
  }
}
