package frc.robot.subsystems.Intake;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class IntakeSubsystem extends SubsystemBase {

    // OBJETOS DO INTAKE
  

    private final IntakeIO io;

    private final IntakeIO.IntakeIOInputs inputs =
        new IntakeIO.IntakeIOInputs();

    // CONSTRUTOR


    public IntakeSubsystem(IntakeIO intakeIO) {
        this.io = intakeIO;
    }

    
    // ATUALIZAÇÃO PERIÓDICA
    

    @Override
    public void periodic() {

        io.updateInputs(inputs);

        Logger.processInputs("Intake", inputs);
    }

    // CONTROLE DOS ROLLERS
   

    public void setIntakePercent(double percent) {

        percent = Math.max(
            IntakeConstants.Rollers.MIN_OUTPUT,
            Math.min(
                IntakeConstants.Rollers.MAX_OUTPUT,
                percent
            )
        );

        io.setIntakePercent(percent);
    }

    // =========================================
    // COLETAR PEÇAS
    // =========================================

    public void intake(double percent) {

        setIntakePercent(Math.abs(percent));
    }

    // =========================================
    // INVERTER OS ROLLERS
    // =========================================

    public void reverseIntake(double percent) {

        setIntakePercent(-Math.abs(percent));
    }

    // =========================================
    // CONTROLE POR VELOCIDADE
    // =========================================

    public void setIntakeVelocity(double velocityRPM) {

        io.setIntakeVelocity(velocityRPM);
    }

    // =========================================
    // PARAR O INTAKE
    // =========================================

    public void stopIntake() {

        io.stop();
    }

    // =========================================
    // LEITURA DOS DADOS
    // =========================================

    public IntakeIO.IntakeIOInputs getIntakeInputs() {

        return inputs;
    }

    public boolean isConnected() {

        return inputs.intakeConnected;
    }

    public boolean isActive() {

        return inputs.intakeActive;
    }

    public boolean isReversed() {

        return inputs.reversed;
    }

    public boolean isJammed() {

        return inputs.intakeJammed;
    }

    // =========================================
    // CONTROLE GERAL
    // =========================================

    public void stopAll() {

        stopIntake();
    }
}