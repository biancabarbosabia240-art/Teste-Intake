package frc.robot.subsystems.elevator;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;

public final class ElevatorCommands {

    private ElevatorCommands() {}

    // SUBIR MANUALMENTE
    

    public static Command moveUp(
        ElevatorSubsystem elevator,
        double voltage
    ) {

        validateVoltage(voltage);

        return Commands.runEnd(

            () -> elevator.moveUp(voltage),

            elevator::stop,

            elevator
        );
    }

  
    // DESCER MANUALMENTE
   

    public static Command moveDown(
        ElevatorSubsystem elevator,
        double voltage
    ) {

        validateVoltage(voltage);

        return Commands.runEnd(

            () -> elevator.moveDown(voltage),

            elevator::stop,

            elevator
        );
    }

  
    // PARAR ELEVADOR
    
    public static Command stopElevator(
        ElevatorSubsystem elevator
    ) {

        return Commands.runOnce(

            elevator::stop,

            elevator
        );
    }

  
    // VALIDAÇÃO DA TENSÃO
    

    private static void validateVoltage(double voltage) {

        if (!Double.isFinite(voltage)
            || voltage <= 0.0
            || voltage > ElevatorConstants.MAX_VOLTAGE) {

            throw new IllegalArgumentException(
                "Invalid elevator voltage"
            );
        }
    }
}