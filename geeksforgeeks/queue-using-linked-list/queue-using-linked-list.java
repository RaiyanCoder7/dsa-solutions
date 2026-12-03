// Node class
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}

// Queue class
class myQueue {
    private Node front;
    private Node rear;
    private int count;
    
    public myQueue() {
        this.front = null;
        this.rear = null;
        this.count = 0;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public void enqueue(int x) {
        Node newNode = new Node(x);
        if(rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    public void dequeue() {
        if(front == null) {
            return;
        }
        front = front.next;
        count--;
        if(front == null) {
            rear = null;
        }
    }

    public int getFront() {
        if(front == null) {
            return -1;
        }
        return front.data;
    }

    public int size() {
        return count;
    }
}
