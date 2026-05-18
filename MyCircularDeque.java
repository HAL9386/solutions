class MyCircularDeque {
    private final DoubleLinkedNode head = new DoubleLinkedNode(0);
    private final DoubleLinkedNode tail = new DoubleLinkedNode(0);
    private int size = 0;
    private final int capacity;

    public MyCircularDeque(int k) {
        this.capacity = k;
        head.next = tail;
        tail.prev = head;
    }

    public boolean insertFront(int value) {
        if (isFull()) {
            return false;
        }
        DoubleLinkedNode node = new DoubleLinkedNode(value);
        head.insertAfter(node);
        size++;
        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) {
            return false;
        }
        DoubleLinkedNode node = new DoubleLinkedNode(value);
        tail.insertBefore(node);
        size++;
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) {
            return false;
        }
        removeNode(head.next);
        size--;
        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) {
            return false;
        }
        removeNode(tail.prev);
        size--;
        return true;
    }

    public int getFront() {
        if (isEmpty()) {
            return -1;
        }
        return head.next.value;
    }

    public int getRear() {
        if (isEmpty()) {
            return -1;
        }
        return tail.prev.value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    private void removeNode(DoubleLinkedNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private static class DoubleLinkedNode {
        private DoubleLinkedNode prev;
        private DoubleLinkedNode next;
        private final int value;

        public DoubleLinkedNode(int value) {
            this.value = value;
        }

        private void insertAfter(DoubleLinkedNode node) {
            node.prev = this;
            node.next = this.next;
            this.next.prev = node;
            this.next = node;
        }

        private void insertBefore(DoubleLinkedNode node) {
            this.prev.insertAfter(node);
        }
    }
}

/*
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */