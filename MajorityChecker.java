import java.util.*;

class MajorityChecker {
    private static final int RANDOM_PROBES = 20;

    private final Map<Integer, List<Integer>> positionsByValue = new HashMap<>();
    private final int[] values;
    private final Random random = new Random();

    public MajorityChecker(int[] arr) {
        values = arr.clone();
        for (int i = 0; i < values.length; i++) {
            positionsByValue.computeIfAbsent(values[i], ignored -> new ArrayList<>()).add(i);
        }
    }

    public int query(int left, int right, int threshold) {
        for (int i = 0; i < RANDOM_PROBES; i++) {
            int candidate = pickCandidateInRange(left, right);
            if (appearsAtLeast(candidate, left, right, threshold)) {
                return candidate;
            }
        }
        return -1;
    }

    private int pickCandidateInRange(int left, int right) {
        int rangeLength = right - left + 1;
        return values[left + random.nextInt(rangeLength)];
    }

    private boolean appearsAtLeast(int candidate, int left, int right, int threshold) {
        return countOccurrencesInRange(candidate, left, right) >= threshold;
    }

    private int countOccurrencesInRange(int candidate, int left, int right) {
        List<Integer> positions = positionsByValue.get(candidate);
        int start = firstIndexAtLeast(positions, left);
        int end = firstIndexGreaterThan(positions, right);
        return end - start;
    }

    private int firstIndexAtLeast(List<Integer> list, int target) {
        int left = 0;
        int right = list.size();
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (target <= list.get(middle)) {
                right = middle;
            } else {
                left = middle + 1;
            }
        }
        return right;
    }

    private int firstIndexGreaterThan(List<Integer> list, int target) {
        int left = 0;
        int right = list.size();
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (target >= list.get(middle)) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }
        return right;
    }
}

/*
 * Your MajorityChecker object will be instantiated and called as such:
 * MajorityChecker obj = new MajorityChecker(arr);
 * int param_1 = obj.query(left,right,threshold);
 */