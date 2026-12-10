package frc.robot.subsystems.Intake;

public final class IntakeConstants {

    private IntakeConstants() {}

    // ROLLERS - ROLETES
  

    public static final class Rollers {

        public static final int MOTOR_COUNT = 2;

        public static final int[] MOTOR_IDS = {
            -1, -1
        };

        public static final boolean[] MOTOR_INVERTED = {
            false, false
        };

        public static final double MAX_OUTPUT = 1.0;
        public static final double MIN_OUTPUT = -1.0;

        private Rollers() {}
    }

    // MECHANICAL - DIMENSÕES MECÂNICAS
    

    public static final class Mechanical {

        // Valores preliminares em metros.
        // Validar posteriormente com o CAD.

        public static final double MIDDLE_WHEELS_DISTANCE_METERS = 0.150;

        public static final double FIRST_WHEELS_DISTANCE_METERS = 0.170;

        public static final double MAIN_BAR_LENGTH_METERS = 0.450;

        public static final double STAR_BAR_LENGTH_METERS = 0.080;

        public static final double EIGHT_WHEELS_BAR_LENGTH_METERS = 0.075;

        private Mechanical() {}
    }
}