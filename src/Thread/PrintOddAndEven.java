package Thread;

public class PrintOddAndEven implements  Runnable{

    static int counter = 1;
    final Object object;

    public PrintOddAndEven(Object object) {
        this.object = object;
    }

    @Override
    public void run() {

        while(counter<=100) {
            if(counter % 2 == 0 && Thread.currentThread().getName().equals("even")) {
                synchronized (object) {
                    System.out.println(Thread.currentThread().getName() + "value---" + counter);
                    counter++;
                    try {
                        object.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

            }

            if(counter % 2 != 0 && Thread.currentThread().getName().equals("odd")) {
                synchronized (object) {
                    System.out.println(Thread.currentThread().getName() + "value---" + counter);
                    counter++;
                    object.notify();
                }

            }
        }

    }

    public static void main(String[] args) {
        Object object1 = new Object();
        Runnable runnable1 = new PrintOddAndEven(object1);
        Runnable runnable2 = new PrintOddAndEven(object1);
        new Thread(runnable1, "even").start();
        new Thread(runnable2, "odd").start();

    }
}
