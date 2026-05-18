import java.util.Random;

class ShuffleArray {
    private final int[] original;
    private final Random random = new Random();

    public ShuffleArray(int[] nums) {
        this.original = nums.clone();
    }

    public int[] reset() {
        return original.clone();
    }

    public int[] shuffle() {
        int[] shuffled = original.clone();
        for (int i = shuffled.length - 1; i > 0; i--) {
            int swappedIndex = random.nextInt(i + 1);
            swap(shuffled, i, swappedIndex);
        }
        return shuffled;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
