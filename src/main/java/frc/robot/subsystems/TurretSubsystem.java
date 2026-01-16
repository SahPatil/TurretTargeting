package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.TurretConstants;

public class TurretSubsystem extends SubsystemBase {
    private final SparkMax m_motor;

    public TurretSubsystem() {
        m_motor = new SparkMax(TurretConstants.kTurretMotorId, MotorType.kBrushless);

        SparkMaxConfig config = new SparkMaxConfig();
        // Set a low current limit to protect the NEO 550
        config.smartCurrentLimit(20); 
        
        m_motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    public void setSpeed(double speed) {
        // Clamp speed to safety limits
        if (speed > TurretConstants.kMaxOutput) speed = TurretConstants.kMaxOutput;
        if (speed < -TurretConstants.kMaxOutput) speed = -TurretConstants.kMaxOutput;
        
        m_motor.set(speed);
    }

    public void stop() {
        m_motor.stopMotor();
    }
}