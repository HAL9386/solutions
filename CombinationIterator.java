class CombinationIterator {
    private final String characters;
    private final int[] selectedPositions;
    private boolean exhausted;

    public CombinationIterator(String characters, int combinationLength) {
        this.characters = characters;
        this.selectedPositions = new int[combinationLength];
        initializeFirstCombination();
        this.exhausted = false;
    }

    public String next() {
        String currentCombination = buildCurrentCombination();
        if (isLastCombination()) {
            markExhausted();
        } else {
            advanceToNextCombination();
        }
        return currentCombination;
    }

    public boolean hasNext() {
        return !exhausted;
    }

    private void initializeFirstCombination() {
        for (int slot = 0; slot < selectedPositions.length; slot++) {
            selectedPositions[slot] = slot;
        }
    }

    private String buildCurrentCombination() {
        StringBuilder combination = new StringBuilder(selectedPositions.length);
        for (int selectedPosition : selectedPositions) {
            combination.append(characters.charAt(selectedPosition));
        }
        return combination.toString();
    }

    private boolean isLastCombination() {
        return findRightmostAdvanceableSlot() == -1;
    }

    private void advanceToNextCombination() {
        int advanceableSlot = findRightmostAdvanceableSlot();
        selectedPositions[advanceableSlot]++;
        rebuildSuffixAfter(advanceableSlot);
    }

    private int findRightmostAdvanceableSlot() {
        for (int slot = selectedPositions.length - 1; slot >= 0; slot--) {
            if (selectedPositions[slot] < rightmostAllowedPosition(slot)) {
                return slot;
            }
        }
        return -1;
    }

    private int rightmostAllowedPosition(int slot) {
        return characters.length() - selectedPositions.length + slot;
    }

    private void rebuildSuffixAfter(int slot) {
        for (int nextSlot = slot + 1; nextSlot < selectedPositions.length; nextSlot++) {
            selectedPositions[nextSlot] = selectedPositions[nextSlot - 1] + 1;
        }
    }

    private void markExhausted() {
        exhausted = true;
    }
}

/*
 * Your CombinationIterator object will be instantiated and called as such:
 * CombinationIterator obj = new CombinationIterator(characters, combinationLength);
 * String param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */

