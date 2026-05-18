import java.util.TreeMap;

class RangeModule {
    private final TreeMap<Integer, Integer> ranges = new TreeMap<>();

    public RangeModule() {

    }

    public void addRange(int left, int right) {
        int mergedLeft = expandLeftBoundary(left);
        int mergedRight = expandRightBoundary(right);
        clearCoveredRanges(mergedLeft, mergedRight);
        ranges.put(mergedLeft, mergedRight);
    }

    public boolean queryRange(int left, int right) {
        var leftRange = ranges.floorEntry(left);
        return leftRange != null && leftRange.getValue() >= right;
    }

    public void removeRange(int left, int right) {
        preserveLeftFragment(left);
        preserveRightFragment(right);
        clearCoveredRanges(left, right);
    }

    private int expandLeftBoundary(int left) {
        var affectedLeft = ranges.floorEntry(left);
        return affectedLeft != null && affectedLeft.getValue() >= left ? affectedLeft.getKey() : left;
    }

    private int expandRightBoundary(int right) {
        var affectedRight = ranges.floorEntry(right);
        return affectedRight != null && affectedRight.getValue() > right ? affectedRight.getKey() : right;
    }

    private void preserveLeftFragment(int left) {
        var affectedLeft = ranges.floorEntry(left);
        if (affectedLeft != null && affectedLeft.getValue() > left) {
            ranges.put(affectedLeft.getKey(), left);
        }
    }

    private void preserveRightFragment(int right) {
        var affectedRight = ranges.floorEntry(right);
        if (affectedRight != null && affectedRight.getValue() > right) {
            ranges.put(right, affectedRight.getValue());
        }
    }

    private void clearCoveredRanges(int left, int right) {
        ranges.subMap(left, right).clear();
    }
}

/*
 * Your RangeModule object will be instantiated and called as such:
 * RangeModule obj = new RangeModule();
 * obj.addRange(left,right);
 * boolean param_2 = obj.queryRange(left,right);
 * obj.removeRange(left,right);
 */