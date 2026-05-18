package traffic_signal_patterns;

import java.util.List;
import java.util.function.Predicate;

class FunctionalTrafficSignal {
    public String trafficSignal(int timer) {
        List<Rule> rules = buildRules();
        for (Rule rule : rules) {
            if (rule.predicate().test(timer)) {
                return rule.signal();
            }
        }
        return "Invalid";
    }

    private List<Rule> buildRules() {
        return List.of(
                new Rule(timer -> timer == 0, "Green"),
                new Rule(timer -> timer == 30, "Orange"),
                new Rule(timer -> 30 < timer && timer <= 90, "Red")
        );
    }

    private record Rule(Predicate<Integer> predicate, String signal) {
    }
}
