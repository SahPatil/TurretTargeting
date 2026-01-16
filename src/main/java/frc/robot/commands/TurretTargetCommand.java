package frc.robot.commands;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.TurretSubsystem;
import frc.robot.Constants.TurretConstants;
import org.photonvision.PhotonCamera;
import org.photonvision.targeting.PhotonTrackedTarget;

public class TurretTargetCommand extends Command {
    private final TurretSubsystem m_turret;
    private final PhotonCamera m_camera;
    private final PIDController m_pid;

    public TurretTargetCommand(TurretSubsystem turret) {
        m_turret = turret;
        m_camera = new PhotonCamera(TurretConstants.kCameraName);
        
        // Setup PID: Setpoint is 0 (we want the target in the center)
        m_pid = new PIDController(TurretConstants.kP, TurretConstants.kI, TurretConstants.kD);
        m_pid.setSetpoint(0);
        m_pid.setTolerance(TurretConstants.kToleranceDegrees);

        addRequirements(m_turret);
    }

    @Override
    public void execute() {
        var result = m_camera.getLatestResult();
        boolean targetFound = false;

        if (result.hasTargets()) {
            for (PhotonTrackedTarget target : result.getTargets()) {
                if (target.getFiducialId() == TurretConstants.kTargetTagId) {
                    // The camera's Yaw is our error. 
                    // Calculate motor speed based on how far from 0.0 we are.
                    double effort = m_pid.calculate(target.getYaw());
                    
                    // Note: You might need to make 'effort' negative (-effort) 
                    // depending on which way your motor is mounted.
                    m_turret.setSpeed(effort);
                    targetFound = true;
                    break; 
                }
            }
        }

        if (!targetFound) {
            m_turret.stop(); // Stop moving if we lose the tag
        }
    }

    @Override
    public void end(boolean interrupted) {
        m_turret.stop();
    }
}