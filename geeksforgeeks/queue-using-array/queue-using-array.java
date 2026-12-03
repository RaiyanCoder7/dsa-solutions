class myQueue {
    private final int[] arr;
    private final int capacity;
    private int front;
    private int rear;
    private int size;
    
    public myQueue(int n) {
        this.capacity = n;
        this.arr = new int[n];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public void enqueue(int x) {
        if(isFull()) {
            return;
        }
        rear = (rear + 1) % capacity;
        arr[rear] = x;
        size++;
    }

    public void dequeue() {
        if(isEmpty()) {
            return;
        }
        front = (front + 1) % capacity;
        size--;
    }

    public int getFront() {
        if(isEmpty()) {
            return -1;
        }
        return arr[front];
    }

    public int getRear() {
        if(isEmpty()) {
            return -1;
        }
        return arr[rear];
    }
}
