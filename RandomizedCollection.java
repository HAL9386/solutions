import java.util.*;

class RandomizedCollection {
    private final Map<Integer, Set<Integer>> positionsByValue;
    private final List<Integer> elements;
    private final Random random;

    public RandomizedCollection() {
        this.positionsByValue = new HashMap<>();
        this.elements = new ArrayList<>();
        this.random = new Random();
    }

    public boolean insert(int val) {
        int position = appendValue(val);
        return recordPosition(val, position);
    }

    public boolean remove(int val) {
        if (!hasValue(val)) {
            return false;
        }

        int positionToRemove = pickAnyPosition(val);
        unrecordPosition(val, positionToRemove);
        closeGap(positionToRemove);
        forgetValueIfAbsent(val);
        return true;
    }

    public int getRandom() {
        int randomIndex = random.nextInt(elements.size());
        return elements.get(randomIndex);
    }

    private boolean hasValue(int val) {
        Set<Integer> positions = positionsByValue.get(val);
        return positions != null && !positions.isEmpty();
    }

    private int appendValue(int val) {
        int position = elements.size();
        elements.add(val);
        return position;
    }

    private boolean recordPosition(int val, int position) {
        Set<Integer> positions = positionsByValue.computeIfAbsent(val, ignored -> new HashSet<>());
        positions.add(position);
        return positions.size() == 1;
    }

    private int pickAnyPosition(int val) {
        return positionsByValue.get(val).iterator().next();
    }

    private void unrecordPosition(int val, int position) {
        positionsByValue.get(val).remove(position);
    }

    private void closeGap(int positionToRemove) {
        int lastPosition = elements.size() - 1;
        if (positionToRemove != lastPosition) {
            int movedValue = elements.get(lastPosition);
            elements.set(positionToRemove, movedValue);
            movePosition(movedValue, lastPosition, positionToRemove);
        }

        elements.remove(lastPosition);
    }

    private void movePosition(int val, int fromPosition, int toPosition) {
        Set<Integer> positions = positionsByValue.get(val);
        positions.remove(fromPosition);
        positions.add(toPosition);
    }

    private void forgetValueIfAbsent(int val) {
        if (positionsByValue.get(val).isEmpty()) {
            positionsByValue.remove(val);
        }
    }
}
