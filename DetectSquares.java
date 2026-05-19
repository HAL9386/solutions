import java.util.HashMap;
import java.util.Map;

class DetectSquares {
    private final Map<Integer, Map<Integer, Integer>> pointCounts = new HashMap<>();

    public DetectSquares() {

    }

    public void add(int[] point) {
        pointCounts.computeIfAbsent(point[0], ignored -> new HashMap<>())
                .merge(point[1], 1, Integer::sum);
    }

    public int count(int[] point) {
        int squareCount = 0;
        for (Map.Entry<Integer, Map<Integer, Integer>> xEntry : pointCounts.entrySet()) {
            int candidateX = xEntry.getKey();
            for (Map.Entry<Integer, Integer> yEntry : xEntry.getValue().entrySet()) {
                int candidateY = yEntry.getKey();
                int diagonalCount = yEntry.getValue();
                if (!formsDiagonalWith(point, candidateX, candidateY)) {
                    continue;
                }
                int sameRowCount = getPointCount(candidateX, point[1]);
                int sameColumnCount = getPointCount(point[0], candidateY);
                squareCount += diagonalCount * sameRowCount * sameColumnCount;
            }
        }
        return squareCount;
    }

    private boolean formsDiagonalWith(int[] point, int x, int y) {
        return x != point[0]
                && Math.abs(x - point[0]) == Math.abs(y - point[1]);
    }

    private int getPointCount(int x, int y) {
        Map<Integer, Integer> countsByY = pointCounts.get(x);
        if (countsByY == null) {
            return 0;
        }
        return countsByY.getOrDefault(y, 0);
    }
}

/*
 * Your DetectSquares object will be instantiated and called as such:
 * DetectSquares obj = new DetectSquares();
 * obj.add(point);
 * int param_2 = obj.count(point);
 */