package traffic_signal_patterns;

class EnumTrafficSignal {
    private enum Signal {
        GREEN("Green"),
        ORANGE("Orange"),
        RED("Red"),
        INVALID("Invalid");

        private final String label;

        Signal(String label) {
            this.label = label;
        }

        public String label() {
            return label;
        }
    }

    public String trafficSignal(int timer) {
        if (timer == 0) {
            return Signal.GREEN.label();
        }
        if (timer == 30) {
            return Signal.ORANGE.label();
        }
        if (timer > 30 && timer <= 90) {
            return Signal.RED.label();
        }
        return Signal.INVALID.label();
    }
}
