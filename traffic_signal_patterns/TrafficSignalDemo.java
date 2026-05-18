package traffic_signal_patterns;

class TrafficSignalDemo {
    public static void main(String[] args) {
        int[] timers = {-1, 0, 15, 30, 45, 90, 91};

        BaselineTrafficSignal base = new BaselineTrafficSignal();
        EnumTrafficSignal enumVersion = new EnumTrafficSignal();
        StrategyTrafficSignal strategyVersion = new StrategyTrafficSignal();
        ChainTrafficSignal chainVersion = new ChainTrafficSignal();
        FunctionalTrafficSignal functionalVersion = new FunctionalTrafficSignal();

        for (int timer : timers) {
            System.out.println("timer=" + timer);
            System.out.println("base=" + base.trafficSignal(timer));
            System.out.println("enum=" + enumVersion.trafficSignal(timer));
            System.out.println("strategy=" + strategyVersion.trafficSignal(timer));
            System.out.println("chain=" + chainVersion.trafficSignal(timer));
            System.out.println("functional=" + functionalVersion.trafficSignal(timer));
            System.out.println();
        }

        StateTrafficLight light = new StateTrafficLight();
        System.out.println("state=" + light.currentSignal());
        light.change();
        System.out.println("state=" + light.currentSignal());
        light.change();
        System.out.println("state=" + light.currentSignal());
        light.change();
        System.out.println("state=" + light.currentSignal());
    }
}
