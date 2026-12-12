// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import au.grapplerobotics.LaserCan;
import au.grapplerobotics.interfaces.LaserCanInterface.Measurement;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DistanceMeter extends SubsystemBase {
  private final LaserCan m_laserCan;
  private boolean m_lastMeasurementWasGood = false;
  private double m_lastDistance_mm = -1.0;
  /** Creates a new DistanceMeter. */
  public DistanceMeter(int canId) {
    m_laserCan = new LaserCan(canId);
  }

  public boolean lastMeasurementWasGood() {
    return m_lastMeasurementWasGood;
  }

  public double getLastDistance_mm() {
    return m_lastDistance_mm;
  }

  @Override
  public void periodic() {
    Measurement measurement = m_laserCan.getMeasurement();
    m_lastMeasurementWasGood = measurement != null;
    if (m_lastMeasurementWasGood) {
      m_lastDistance_mm = measurement.distance_mm;
    }
    double distance_mm = measurement == null ? -1 : measurement.distance_mm;
    SmartDashboard.putNumber("distance", distance_mm);
  }
}
