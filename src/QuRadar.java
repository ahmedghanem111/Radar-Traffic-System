import java.util.ArrayList;
import java.util.List;

public class QuRadar {

    private List<Rule> rules;
    private List<Fine> fines;

    public QuRadar() {

        rules = new ArrayList<>();
        fines = new ArrayList<>();

        rules.add(new SpeedRule());
        rules.add(new SeatbeltRule());
    }

    public void processObservation(Observation observation) {

        List<Violation> violations = new ArrayList<>();

        for (Rule rule : rules) {

            Violation violation = rule.check(observation);

            if (violation != null) {
                violations.add(violation);
            }
        }

        if (!violations.isEmpty()) {

            Fine fine = new Fine(
                    observation.getPlateNumber(),
                    violations
            );

            fines.add(fine);
        }
    }

    public List<Fine> getAllPossibleFines() {
        return fines;
    }
}