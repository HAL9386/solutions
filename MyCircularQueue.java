class MyCircularQueue {
    private final int[] buffer;
    private final int capacity;
    private int size = 0;
    private int frontIndex = 0;
    private int rearIndex = 0;

    public MyCircularQueue(int k) {
        this.buffer = new int[k];
        this.capacity = k;
    }

    public boolean enQueue(int value) {
        if (isFull()) {
            return false;
        }
        appendToRear(value);
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) {
            return false;
        }
        removeFrontElement();
        return true;
    }

    public int Front() {
        if (isEmpty()) {
            return -1;
        }
        return frontValue();
    }

    public int Rear() {
        if (isEmpty()) {
            return -1;
        }
        return rearValue();
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    private void appendToRear(int value) {
        buffer[rearIndex] = value;
        rearIndex = nextIndex(rearIndex);
        size++;
    }

    private void removeFrontElement() {
        frontIndex = nextIndex(frontIndex);
        size--;
    }

    private int frontValue() {
        return buffer[frontIndex];
    }

    private int rearValue() {
        return buffer[previousIndex(rearIndex)];
    }

    private int nextIndex(int index) {
        return (index + 1) % capacity;
    }

    private int previousIndex(int index) {
        return (index - 1 + capacity) % capacity;
    }
}

/*
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */