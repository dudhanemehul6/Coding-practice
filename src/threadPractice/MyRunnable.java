package threadPractice;

import javax.swing.plaf.TableHeaderUI;

public class MyRunnable implements  Runnable{


    @Override
    public void run() {
        for(int i=0; i<=10; i++) {
            System.out.println("Mehul mohand dudhane");
        }
    }

    public static void main(String[] args) {
        Runnable runnable = new MyRunnable();
        runnable.run();
        Thread t = new Thread(runnable);
        t.start();
    }
}
