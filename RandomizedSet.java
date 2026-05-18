import java.util.*;

class RandomizedSet {
    private final List<Integer> elements;
    private final Map<Integer, Integer> positions;
    private final Random random;

    public RandomizedSet() {
        this.elements = new ArrayList<>();
        this.positions = new HashMap<>();
        this.random = new Random();
    }

    public boolean insert(int value) {
        if (positions.containsKey(value)) {
            return false;
        }

        appendValue(value);
        return true;
    }

    public boolean remove(int value) {
        Integer position = positions.get(value);
        if (position == null) {
            return false;
        }

        removeValueAt(position);
        return true;
    }

    public int getRandom() {
        return elements.get(random.nextInt(elements.size()));
    }

    private void appendValue(int value) {
        positions.put(value, elements.size());
        elements.add(value);
    }

    private void removeValueAt(int position) {
        int valueToRemove = elements.get(position);
        int lastPosition = elements.size() - 1;

        if (position != lastPosition) {
            moveTailValueTo(position);
        }

        elements.remove(lastPosition);
        positions.remove(valueToRemove);
    }

    private void moveTailValueTo(int targetPosition) {
        int lastPosition = elements.size() - 1;
        int tailValue = elements.get(lastPosition);
        elements.set(targetPosition, tailValue);
        positions.put(tailValue, targetPosition);
    }
}
