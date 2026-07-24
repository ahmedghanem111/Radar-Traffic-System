public class SpeedRule implements Rule {

    @Override
    public Violation check(Observation observation) {
        int maxSpeed = 0;
        switch (observation.getCarType()) {
            case PRIVATE:
                maxSpeed = 80;
                break;
            case TRUCK:
                maxSpeed = 60;
                break;
            case BUS:
                maxSpeed = 80;   // أو القيمة المطلوبة في السؤال لو محددها
                break;
        }

        if (observation.getSpeed() > maxSpeed) {
            return new Violation(
                    "Speed of " + observation.getSpeed() + " exceeded max allowed " + maxSpeed, 300
            );
        }
        return null;
    }
}