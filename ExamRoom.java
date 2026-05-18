import java.util.TreeSet;

class ExamRoom {
    private final TreeSet<Integer> occupiedSeats = new TreeSet<>();
    private final int lastSeatIndex;

    public ExamRoom(int n) {
        lastSeatIndex = n - 1;
    }

    public int seat() {
        int seatToTake = chooseBestSeat();
        occupiedSeats.add(seatToTake);
        return seatToTake;
    }

    private int chooseBestSeat() {
        if (occupiedSeats.isEmpty()) {
            return 0;
        }

        SeatCandidate bestCandidate = considerLeftEdge();
        bestCandidate = considerMiddleGaps(bestCandidate);
        bestCandidate = considerRightEdge(bestCandidate);
        return bestCandidate.seat;
    }

    private SeatCandidate considerLeftEdge() {
        return new SeatCandidate(0, occupiedSeats.first());
    }

    private SeatCandidate considerMiddleGaps(SeatCandidate bestCandidate) {
        Integer previousSeat = null;
        for (int currentSeat : occupiedSeats) {
            if (previousSeat != null) {
                int distance = (currentSeat - previousSeat) / 2;
                int candidateSeat = previousSeat + distance;
                SeatCandidate candidate = new SeatCandidate(candidateSeat, distance);
                bestCandidate = betterCandidate(bestCandidate, candidate);
            }
            previousSeat = currentSeat;
        }
        return bestCandidate;
    }

    private SeatCandidate considerRightEdge(SeatCandidate bestCandidate) {
        int distance = lastSeatIndex - occupiedSeats.last();
        SeatCandidate candidate = new SeatCandidate(lastSeatIndex, distance);
        return betterCandidate(bestCandidate, candidate);
    }

    private SeatCandidate betterCandidate(SeatCandidate currentBest, SeatCandidate contender) {
        if (contender.distance > currentBest.distance) {
            return contender;
        }
        if (contender.distance == currentBest.distance && contender.seat < currentBest.seat) {
            return contender;
        }
        return currentBest;
    }

    public void leave(int p) {
        occupiedSeats.remove(p);
    }

    private static final class SeatCandidate {
        private final int seat;
        private final int distance;

        private SeatCandidate(int seat, int distance) {
            this.seat = seat;
            this.distance = distance;
        }
    }
}

/*
 * Your ExamRoom object will be instantiated and called as such:
 * ExamRoom obj = new ExamRoom(n);
 * int param_1 = obj.seat();
 * obj.leave(p);
 */