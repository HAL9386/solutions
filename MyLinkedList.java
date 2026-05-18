class MyLinkedList {
    private final DoubleLinkedNode head;
    private final DoubleLinkedNode tail;

    public MyLinkedList() {
        head = new DoubleLinkedNode(0);
        tail = new DoubleLinkedNode(0);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int index) {
        DoubleLinkedNode node = nodeAt(index);
        if (node == null) {
            return -1;
        }
        return node.val;
    }

    public void addAtHead(int val) {
        head.insertAfter(new DoubleLinkedNode(val));
    }

    public void addAtTail(int val) {
        tail.insertBefore(new DoubleLinkedNode(val));
    }

    public void addAtIndex(int index, int val) {
        DoubleLinkedNode node = positionAt(index);
        if (node != null) {
            node.insertBefore(new DoubleLinkedNode(val));
        }
    }

    public void deleteAtIndex(int index) {
        DoubleLinkedNode node = nodeAt(index);
        if (node != null) {
            node.detach();
        }
    }

    private DoubleLinkedNode positionAt(int index) {
        DoubleLinkedNode current = head.next;
        for (int i = 0; i < index; i++) {
            if (current == null) {
                return null;
            }
            current = current.next;
        }
        return current;
    }

    private DoubleLinkedNode nodeAt(int index) {
        DoubleLinkedNode node = positionAt(index);
        if (node == null || node == tail) {
            return null;
        }
        return node;
    }

    private static class DoubleLinkedNode {
        private DoubleLinkedNode prev = null;
        private DoubleLinkedNode next = null;
        private final int val;

        public DoubleLinkedNode(int val) {
            this.val = val;
        }

        private void insertAfter(DoubleLinkedNode node) {
            node.prev = this;
            node.next = this.next;
            this.next.prev = node;
            this.next = node;
        }

        private void insertBefore(DoubleLinkedNode node) {
            node.next = this;
            node.prev = this.prev;
            this.prev.next = node;
            this.prev = node;
        }

        private void detach() {
            this.prev.next = this.next;
            this.next.prev = this.prev;
        }
    }
}

/*
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */