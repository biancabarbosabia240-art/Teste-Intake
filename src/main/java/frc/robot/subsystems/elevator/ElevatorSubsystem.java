package frc.robot.subsystems.elevator;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ElevatorSubsystem extends SubsystemBase {

    // COMUNICAÇÃO COM O MOTOR

    private final ElevatorIO io;

    private final ElevatorIOInputsAutoLogged inputs =
        new ElevatorIOInputsAutoLogged();

    // CONSTRUTOR
  

    public ElevatorSubsystem(ElevatorIO io) {

        this.io = io;

        // Ativa o modo de freio.
        io.setBrakeMode(true);
    }

   
    // ATUALIZAÇÃO DOS DADOS
    

    @Override
    public void periodic() {

        // Recebe informações do motor.
        io.updateInputs(inputs);

        // Registra informações no AdvantageKit.
        Logger.processInputs("Elevator", inputs);

        // Verifica se o hardware está pronto.
        if (!isHardwareReady()) {
            io.stop();
        }
    }

    // VERIFICAÇÃO DO HARDWARE
    

    public boolean isHardwareReady() {

        return inputs.hardwareReady
            && inputs.motorConnected;
    }

    // CONTROLE DE TENSÃO
  
    public void setVoltage(double volts) {

        // Verifica se a tensão é válida.
        if (!Double.isFinite(volts)) {
            stop();
            return;
        }

        // Verifica se o motor está pronto.
        if (!isHardwareReady()
            || !DriverStation.isEnabled()) {

            stop();
            return;
        }

        // Limita a tensão máxima.
        double safeVoltage = MathUtil.clamp(
            volts,
            -ElevatorConstants.MAX_VOLTAGE,
            ElevatorConstants.MAX_VOLTAGE
        );

        // Envia a tensão ao motor.
        io.setVoltage(safeVoltage);
    }

    // SUBIR E DESCER MANUALMENTE

    public void moveUp(double voltage) {

        if (voltage <= 0.0) {
            stop();
            return;
        }

        setVoltage(voltage);
    }

    public void moveDown(double voltage) {

        if (voltage <= 0.0) {
            stop();
            return;
        }

        setVoltage(-voltage);
    }


   // Parar Elevador

    public void stop() {

        io.stop();
    }


    // MODO DE FREIO
  

    public void setBrakeMode(boolean enabled) {

        io.setBrakeMode(enabled);
    }

   
    // LEITURA DOS DADOS
   

    public double getAppliedVoltage() {

        return inputs.appliedVolts;
    }

    public double getCurrentAmps() {

        return inputs.currentAmps;
    }

    public double getTemperatureCelsius() {

        return inputs.temperatureCelsius;
    }

    public boolean isMotorConnected() {

        return inputs.motorConnected;
    }
}