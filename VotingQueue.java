public class VotingQueue {

    private int[] ids;
    private int front = 0;
    private int rear = -1;
    private int size = 0;

    public VotingQueue(int capacity) {
        ids = new int[capacity];
    }

    public boolean enqueue(int id) {

        if (size == ids.length) {
            return false;
        }

        rear = (rear + 1) % ids.length;
        ids[rear] = id;
        size++;

        return true;
    }

    public int dequeue() {

        if (size == 0) {
            return -1;
        }

        int id = ids[front];

        front = (front + 1) % ids.length;
        size--;

        return id;
    }
}