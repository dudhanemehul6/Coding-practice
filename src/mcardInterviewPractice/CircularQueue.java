package mcardInterviewPractice;

public class CircularQueue {

    public int[] queue;
    public int capacity;
    public int front, rear;

    public CircularQueue(int capacity) {
        this.capacity = capacity;
        this.queue = new int[capacity];
        front = rear = -1;
    }

    public boolean isFull() {
        return front == (rear+1)% capacity;
    }

    public boolean isEmpty() {
        return front == -1 && rear ==-1;
    }

    public void enqueue(int data) {
        if (isFull()) {
            System.out.println("quuee is full");
            return;
        } else if(isEmpty()) {
            front = front + 1;
        }
        rear = (rear+1)%capacity;
        queue[rear] = data;
    }

    public int dequeue() {
        if(isEmpty()) {
            System.out.println("queue is empty");
            return -1;
        } else if(front == rear) {
            int data = queue[front];
            queue[front] = -1;
            front = -1;
            rear = 1;
            return data;
        } else {
            int data = queue[front];
            queue[front] = -1;
            front = (front + 1)%capacity;
            return  data;
        }
    }

    public void display() {
       int i = front;
       while (i!=rear) {
           System.out.print(queue[i]+ " ");
           i = (i+1)%capacity;
       }
        System.out.println(queue[i]);
    }

    public static void main(String[] args) {
        CircularQueue circularQueue = new CircularQueue(4);
        circularQueue.enqueue(10);
        circularQueue.enqueue(10);
        circularQueue.enqueue(10);
        circularQueue.enqueue(10);
//        circularQueue.dequeue();
        circularQueue.display();
//        circularQueue.enqueue(10);
//        circularQueue.display();
    }
}
