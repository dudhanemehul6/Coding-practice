package Thread;

public class MyThread extends Thread{

    @Override
    public void run() {
        System.out.println("Mehul Duahen----------------");
    }

    public static void main(String[] args) {
        Thread t = new MyThread();
        t.start();
    }
}
