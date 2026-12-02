// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;


/**
 * The methods in this class are called automatically corresponding to each mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends TimedRobot {
  /**
   * This function is run when the robot is first started up and should be used for any
   * initialization code.
   */
    private final PWMSparkMax LeftMotor1 = new PWMSparkMax(0);
    private final PWMSparkMax LeftMotor2 = new PWMSparkMax(1);
    private final PWMSparkMax RightMotor1 = new PWMSparkMax(2);
    private final PWMSparkMax RightMotor2 = new PWMSparkMax(3);

  public Robot() {}
@Override
    public void robotInit() {
        // Sol motorları ileri gitmek için ters çevirdik
        LeftMotor1.setInverted(true);
        LeftMotor2.setInverted(true);
    }
  @Override
  public void robotPeriodic() {}

  @Override
  public void autonomousInit() {}

  @Override
  public void autonomousPeriodic() {
    LeftMotor1.set(0.3); // Set the motor speed to 50%
    LeftMotor2.set(0.3); // Set the motor speed to 50%
    RightMotor1.set(0.3); // Set the motor speed to 50%
    RightMotor2.set(0.3); // Set the motor speed to 50%
  }

  @Override
  public void teleopInit() {}

  @Override
  public void teleopPeriodic() {}

  @Override
  public void disabledInit() {}

  @Override
  public void disabledPeriodic() {}

  @Override
  public void testInit() {}

  @Override
  public void testPeriodic() {}

  @Override
  public void simulationInit() {}

  @Override
  public void simulationPeriodic() {}
}
