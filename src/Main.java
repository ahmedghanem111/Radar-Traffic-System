import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        QuRadar radar = new QuRadar();
        Observation observation = new Observation(
                "ABC123",
                LocalDateTime.now(),
                CarType.PRIVATE,
                94,
                false
        );
        radar.processObservation(observation);

        for (Fine fine : radar.getAllPossibleFines()) {
            System.out.println("Traffic Fine for Car: " + fine.getPlateNumber());

            for (Violation violation : fine.getViolations()) {
                System.out.println(
                        violation.getDescription() + " : " + violation.getFee() + " EGP"
                );
            }

            System.out.println("Total = " + fine.getTotalAmount() + " EGP");
        }
    }
}