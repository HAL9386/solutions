package traffic_signal_patterns;

class StateTrafficLight {
    private LightState state = new GreenState();

    public String currentSignal() {
        return state.label();
    }

    public void change() {
        state = state.next();
    }

    private interface LightState {
        LightState next();

        String label();
    }

    private static class GreenState implements LightState {
        public LightState next() {
            return new OrangeState();
        }

        public String label() {
            return "Green";
        }
    }

    private static class OrangeState implements LightState {
        public LightState next() {
            return new RedState();
        }

        public String label() {
            return "Orange";
        }
    }

    private static class RedState implements LightState {
        public LightState next() {
            return new GreenState();
        }

        public String label() {
            return "Red";
        }
    }
}
