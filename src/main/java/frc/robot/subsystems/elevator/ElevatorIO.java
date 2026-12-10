package frc.robot.subsystems.elevator;

import org.littletonrobotics.junction.AutoLog;

public interface ElevatorIO {

    // DADOS RECEBIDOS DO HARDWARE
  

    @AutoLog
    class ElevatorIOInputs {

        // Estado do motor
        public boolean motorConnected = false;
        public boolean hardwareReady = false;

        // Dados elétricos
        public double appliedVolts = 0.0;
        public double currentAmps = 0.0;
        public double temperatureCelsius = 0.0;
    }

    // ATUALIZAÇÃO DOS DADOS

    default void updateInputs(ElevatorIOInputs inputs) {}

   
    // CONTROLE DO MOTOR
   

    default void setVoltage(double volts) {}

    
    // PARADA DO MOTOR
   

    default void stop() {}

    
    // MODO DE FREIO
    default void setBrakeMode(boolean enabled) {}

}