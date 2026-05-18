package traffic_signal_patterns;

import java.util.List;

class StrategyTrafficSignal {
    private final List<SignalRule> rules = List.of(
        new ExactRule(0, "Green"),
        new ExactRule(30, "Orange"),
        new RangeRule(31, 90, "Red")
    );

    public String trafficSignal(int timer) {
        for (SignalRule rule : rules) {
            if (rule.matches(timer)) {
                return rule.signal();
            }
        }
        return "Invalid";
    }

    private interface SignalRule {
        boolean matches(int timer);

        String signal();
    }

    private static class ExactRule implements SignalRule {
        private final int target;
        private final String signal;

        private ExactRule(int target, String signal) {
            this.target = target;
            this.signal = signal;
        }

        public boolean matches(int timer) {
            return timer == target;
        }

        public String signal() {
            return signal;
        }
    }

    private static class RangeRule implements SignalRule {
        private final int left;
        private final int right;
        private final String signal;

        private RangeRule(int left, int right, String signal) {
            this.left = left;
            this.right = right;
            this.signal = signal;
        }

        public boolean matches(int timer) {
            return timer >= left && timer <= right;
        }

        public String signal() {
            return signal;
        }
    }
}
