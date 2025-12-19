package mcardInterviewPractice;

import java.util.Scanner;

public class Queue {

    public int[] queue;
    public int front, rear;
    public int capacity;

    public Queue(int capacity) {
        this.queue =  new int[capacity];
        this.front = this.rear = -1;
        this.capacity = capacity;
    }

    public void enqueue(int data) {
        if(isFull()) {
            System.out.println("queue is fulll");
            return;
        } else if(isEmpty()) {
            front = front + 1;
        }
        rear = rear + 1;
        queue[rear] = data;

    }

    public int dequeue() {
        if(isEmpty()) {
            System.out.println("queue is empty");
            return  -1;
        } else if(front == rear) {
            int data = queue[front];
            queue[front] = -1;
            front = rear = -1;
            return  data;
        }
        int data = queue[front];
        queue[front] = -1;
        front = front + 1;
        return data;
    }

    public boolean isFull() {
        return rear == capacity-1;
    }

    public boolean isEmpty() {
        return front == -1 && rear == -1;
    }

    public void display() {
        if(isEmpty()) {
            System.out.println("queue is empty");
        }
        for(int i=front; i<=rear; i++) {
            System.out.println(queue[i]);
        }
    }

    public static void main(String[] args) {
        Queue queue1 = new Queue(5);
        queue1.enqueue(10);
        queue1.enqueue(20);
        queue1.enqueue(30);
        queue1.enqueue(40);
        queue1.dequeue();
        queue1.dequeue();
        queue1.dequeue();
        queue1.dequeue();
        queue1.enqueue(10);
        queue1.display();
    }
}
