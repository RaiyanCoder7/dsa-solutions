class MyHashMap {
    private static class Node {
        final int key;
        int value;
        Node next;

        Node(int key, int value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private static final int CAPACITY = 1009;
    private final Node[] buckets;

    public MyHashMap() {
        this.buckets = new Node[CAPACITY];
    }

    private int index(int key) {
        return key % buckets.length;
    }

    public void put(int key, int value) {
        int idx = index(key);
        Node curr = buckets[idx];

        while (curr != null) {
            if (curr.key == key) {
                curr.value = value;
                return;
            }
            curr = curr.next;
        }

        buckets[idx] = new Node(key, value, buckets[idx]);
    }

    public int get(int key) {
        int idx = index(key);
        Node curr = buckets[idx];

        while (curr != null) {
            if (curr.key == key) {
                return curr.value;
            }
            curr = curr.next;
        }

        return -1;
    }

    public void remove(int key) {
        int idx = index(key);
        Node prev = null;
        Node curr = buckets[idx];

        while (curr != null) {
            if (curr.key == key) {
                if (prev == null) {
                    buckets[idx] = curr.next;
                } else {
                    prev.next = curr.next;
                }
                return;
            }
            prev = curr;
            curr = curr.next;
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */