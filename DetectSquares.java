import java.util.HashMap;
import java.util.Map;

class DetectSquares {
    private final Map<Integer, Map<Integer, Integer>> pointCount = new HashMap<>();

    public DetectSquares() {

    }

    public void add(int[] point) {
        pointCount.computeIfAbsent(point[0], ignored -> new HashMap<>())
                .merge(point[1], 1, Integer::sum);
    }

    public int count(int[] point) {
        int result = 0;
        for (Map.Entry<Integer, Map<Integer, Integer>> xEntry : pointCount.entrySet()) {
            int diagonalCandidatePointX = xEntry.getKey();
            for (Map.Entry<Integer, Integer> yEntry : xEntry.getValue().entrySet()) {
                int diagonalCandidatePointY = yEntry.getKey();
                int diagonalCandidatePointCount = yEntry.getValue();
                if (diagonalCandidatePointX == point[0] && diagonalCandidatePointY == point[1]) {
                    continue;
                }
                if (Math.abs(diagonalCandidatePointX - point[0]) != Math.abs(diagonalCandidatePointY - point[1])) {
                    continue;
                }
                int candidate1Count = getPointCount(diagonalCandidatePointX, point[1]);
                int candidate2Count = getPointCount(point[0], diagonalCandidatePointY);
                if (candidate1Count == 0 || candidate2Count == 0) {
                    continue;
                }
                result += diagonalCandidatePointCount * candidate1Count * candidate2Count;
            }
        }
        return result;
    }

    private int getPointCount(int x, int y) {
        Map<Integer, Integer> yCount = pointCount.get(x);
        if (yCount == null) {
            return 0;
        }
        return yCount.getOrDefault(y, 0);
    }
}

/*
 * Your DetectSquares object will be instantiated and called as such:
 * DetectSquares obj = new DetectSquares();
 * obj.add(point);
 * int param_2 = obj.count(point);
 */