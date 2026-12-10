package frc.robot.subsystems.Intake;

import org.littletonrobotics.junction.LogTable;
import org.littletonrobotics.junction.inputs.LoggableInputs;

public interface IntakeIO {

    // ENTRADAS DOS ROLLERS


    public static class IntakeIOInputs implements LoggableInputs {

        public boolean intakeConnected = false;
        public boolean intakeActive = false;
        public boolean reversed = false;
        public boolean intakeJammed = false;

        // Valores comandados
        public double intakePercent = 0.0;
        public double intakeSetpointRPM = 0.0;

        // Valores medidos
        public double intakeVelocityRPM = 0.0;
        public double intakeCurrentAmps = 0.0;
        public double intakeAppliedVolts = 0.0;

        @Override
        public void toLog(LogTable table) {

            table.put("IntakeConnected", intakeConnected);
            table.put("IntakeActive", intakeActive);
            table.put("Reversed", reversed);
            table.put("IntakeJammed", intakeJammed);

            table.put("IntakePercent", intakePercent);
            table.put("IntakeSetpointRPM", intakeSetpointRPM);

            table.put("IntakeVelocityRPM", intakeVelocityRPM);
            table.put("IntakeCurrentAmps", intakeCurrentAmps);
            table.put("IntakeAppliedVolts", intakeAppliedVolts);
        }

        @Override
        public void fromLog(LogTable table) {

            intakeConnected =
                table.get("IntakeConnected", intakeConnected);

            intakeActive =
                table.get("IntakeActive", intakeActive);

            reversed =
                table.get("Reversed", reversed);

            intakeJammed =
                table.get("IntakeJammed", intakeJammed);

            intakePercent =
                table.get("IntakePercent", intakePercent);

            intakeSetpointRPM =
                table.get("IntakeSetpointRPM", intakeSetpointRPM);

            intakeVelocityRPM =
                table.get("IntakeVelocityRPM", intakeVelocityRPM);

            intakeCurrentAmps =
                table.get("IntakeCurrentAmps", intakeCurrentAmps);

            intakeAppliedVolts =
                table.get("IntakeAppliedVolts", intakeAppliedVolts);
        }
    }

  
    // COMUNICAÇÃO
  
    default void updateInputs(IntakeIOInputs inputs) {}


    // CONTROLE DOS DOIS MOTORES
   

    default void setIntakePercent(double percent) {}

    default void setIntakeVelocity(double velocityRPM) {}

    default void stop() {}
}