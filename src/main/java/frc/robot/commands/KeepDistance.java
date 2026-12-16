// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.drive.Drive;
import java.util.function.DoubleSupplier;
import org.littletonrobotics.junction.Logger;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class KeepDistance extends Command {
  private final double m_targetDistance; // millimeters
  private final DoubleSupplier m_distanceSupplier; // millimeters
  private final Drive m_drive;
  private double m_error; // millimeters
  private double m_kP; // Proportial control factor
  private double m_maxSpeed;
  private double m_requestedSpeed_m_per_s; // meters/second

  /** Creates a new KeepDistance. */
  public KeepDistance(
      double targetDistance,
      DoubleSupplier distanceSupplier,
      Drive drive,
      double maxSpeed,
      double kP) {
    m_targetDistance = targetDistance;
    m_distanceSupplier = distanceSupplier;
    m_drive = drive;
    m_maxSpeed = maxSpeed;
    m_kP = kP;
    addRequirements(m_drive);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    m_error = m_distanceSupplier.getAsDouble() - m_targetDistance;
    m_requestedSpeed_m_per_s = m_kP * m_error;
    Logger.recordOutput("KeepDistance/Error", m_error);
    Logger.recordOutput("KeepDistance/Requested Speed (unclamped)", m_requestedSpeed_m_per_s);
    m_requestedSpeed_m_per_s = MathUtil.clamp(m_requestedSpeed_m_per_s, -m_maxSpeed, m_maxSpeed);
    Logger.recordOutput("KeepDistance/Requested Speed (clamped)", m_requestedSpeed_m_per_s);
    System.out.println(m_requestedSpeed_m_per_s);
    m_drive.runVelocity(new ChassisSpeeds(-m_requestedSpeed_m_per_s, 0.0, 0.0));
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
