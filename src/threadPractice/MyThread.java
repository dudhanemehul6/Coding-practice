package threadPractice;

public class MyThread extends Thread {

    @Override
    public void run() {
        for(int i=0; i<=10; i++) {
            System.out.println("Mehjhl dhdnane" + Thread.currentThread().getName());
        }

    }

    public static void main(String[] args) {
        Thread t = new MyThread();
        t.start();
    }

}
