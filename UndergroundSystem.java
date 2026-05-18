import java.util.HashMap;
import java.util.Map;

class UndergroundSystem {
    private final Map<Integer, StationTime> checkInDB = new HashMap<>();
    private final Map<String, Map<String, Integer>> totalCommuterTime = new HashMap<>();
    private final Map<String, Map<String, Integer>> commuterCount = new HashMap<>();

    public UndergroundSystem() {

    }

    public void checkIn(int id, String stationName, int t) {
        checkInDB.put(id, new StationTime(stationName, t));
    }

    public void checkOut(int id, String stationName, int t) {
        StationTime st = checkInDB.remove(id);
        String startStation = st.station;
        int startTime = st.time;
        recordCommuterTime(startStation, stationName, t - startTime);
    }

    public double getAverageTime(String startStation, String endStation) {
        int totalTime = totalCommuterTime.get(startStation).get(endStation);
        int totalCount = commuterCount.get(startStation).get(endStation);
        return (double) totalTime / totalCount;
    }

    private void recordCommuterTime(String startStation, String endStation, int t) {
        Map<String, Integer> commuter = totalCommuterTime.computeIfAbsent(startStation, k -> new HashMap<>());
        commuter.put(endStation, commuter.getOrDefault(endStation, 0) + t);
        Map<String, Integer> count = commuterCount.computeIfAbsent(startStation, k -> new HashMap<>());
        count.put(endStation, count.getOrDefault(endStation, 0) + 1);
    }

    private record StationTime(String station, int time) {
    }
}

/*
 * Your UndergroundSystem object will be instantiated and called as such:
 * UndergroundSystem obj = new UndergroundSystem();
 * obj.checkIn(id,stationName,t);
 * obj.checkOut(id,stationName,t);
 * double param_3 = obj.getAverageTime(startStation,endStation);
 */