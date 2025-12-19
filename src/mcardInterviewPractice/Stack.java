package mcardInterviewPractice;

public class Stack {
    public int[] stack;
    public int top;
    public int capacity;

    public Stack(int capacity) {
        this.stack = new int[capacity];
        this.top = -1;
        this.capacity = capacity;
    }

    public void push(int data) {
        if(isFull()) {
            System.out.println("stack is full");
            return;
        }
        top = top+1;
        stack[top] = data;
    }

    public int pop() {
        if(isEmpty()) {
            System.out.println("stack is empty");
            return -1;
        }
        int data = stack[top];
        stack[top] = -1;
        top = top-1;
        return data;
    }

    public boolean isFull() {
        return top == capacity-1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void display() {
        for(int i=0; i<=top; i++) {
            if(isEmpty()) {
                System.out.println("stack is empty");
                return;
            }
            System.out.println(stack[i]);
        }
    }

    public static void main(String[] args) {
        Stack stack1 = new Stack(5);
        stack1.push(10);
        stack1.push(20);
        stack1.push(30);
        stack1.push(40);
        stack1.pop();
        stack1.display();
    }
}
