package traffic_signal_patterns;

class ChainTrafficSignal {
    private final SignalHandler chain;

    public ChainTrafficSignal() {
        chain = new ExactHandler(0, "Green");
        chain.setNext(new ExactHandler(30, "Orange"))
             .setNext(new RangeHandler(31, 90, "Red"));
    }

    public String trafficSignal(int timer) {
        return chain.handle(timer);
    }

    private abstract static class SignalHandler {
        private SignalHandler next;

        public SignalHandler setNext(SignalHandler next) {
            this.next = next;
            return next;
        }

        public String handle(int timer) {
            if (canHandle(timer)) {
                return signal();
            }
            return next == null ? "Invalid" : next.handle(timer);
        }

        protected abstract boolean canHandle(int timer);

        protected abstract String signal();
    }

    private static class ExactHandler extends SignalHandler {
        private final int target;
        private final String signal;

        private ExactHandler(int target, String signal) {
            this.target = target;
            this.signal = signal;
        }

        protected boolean canHandle(int timer) {
            return timer == target;
        }

        protected String signal() {
            return signal;
        }
    }

    private static class RangeHandler extends SignalHandler {
        private final int left;
        private final int right;
        private final String signal;

        private RangeHandler(int left, int right, String signal) {
            this.left = left;
            this.right = right;
            this.signal = signal;
        }

        protected boolean canHandle(int timer) {
            return timer >= left && timer <= right;
        }

        protected String signal() {
            return signal;
        }
    }
}
