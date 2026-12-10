package frc.robot.subsystems.elevator;

import edu.wpi.first.math.MathUtil;

public class ElevatorIOSim implements ElevatorIO {

    // ESTADO DA SIMULAÇÃO
    

    private double appliedVoltage = 0.0;

    private boolean brakeEnabled = true;

  
    // ATUALIZAÇÃO DOS DADOS
  

    @Override
    public void updateInputs(ElevatorIOInputs inputs) {

        // Simula a conexão do motor.
        inputs.motorConnected = true;

        // Informa que a simulação está pronta.
        inputs.hardwareReady = true;

        // Informa a tensão aplicada.
        inputs.appliedVolts = appliedVoltage;

        // Corrente ainda não modelada.
        inputs.currentAmps = 0.0;

        // Temperatura ainda não modelada.
        inputs.temperatureCelsius = 0.0;
    }

 
    // CONTROLE DO MOTOR
  

    @Override
    public void setVoltage(double volts) {

        // Verifica se o valor é válido.
        if (!Double.isFinite(volts)) {
            stop();
            return;
        }

        // Limita a tensão conforme as constantes.
        appliedVoltage = MathUtil.clamp(
            volts,
            -ElevatorConstants.MAX_VOLTAGE,
            ElevatorConstants.MAX_VOLTAGE
        );
    }

    // PARADA DO MOTOR
   

    @Override
    public void stop() {

        appliedVoltage = 0.0;
    }

    // MODO DE FREIO
   

    @Override
    public void setBrakeMode(boolean enabled) {

        brakeEnabled = enabled;
    }

}