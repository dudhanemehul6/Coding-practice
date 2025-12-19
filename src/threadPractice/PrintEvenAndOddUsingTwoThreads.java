package threadPractice;

public class PrintEvenAndOddUsingTwoThreads implements Runnable {

    public static int counter;
    Object object;

    public PrintEvenAndOddUsingTwoThreads(Object object) {
        this.object = object;
    }



    @Override
    public void run() {
        while (counter<=50) {
            if(counter % 2 ==0 && Thread.currentThread().getName().equals("even")) {
                synchronized (object) {
                    System.out.println(Thread.currentThread().getName()+"-"+counter);
                    counter++;
                    try {
                        object.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            } else if(counter % 2!=0 && Thread.currentThread().getName().equals("odd")) {
                synchronized (object) {
                    System.out.println(Thread.currentThread().getName()+"-"+counter);
                    counter++;
                    object.notify();
                }
            }
        }
    }

    public static void main(String[] args) {
        Object object1 = new Object();
        Runnable runnable = new PrintEvenAndOddUsingTwoThreads(object1);
        Thread t1 = new Thread(runnable, "even");
        Thread t2 = new Thread(runnable, "odd");
        t1.start();
        t2.start();

    }
}
