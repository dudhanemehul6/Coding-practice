package threadPractice;

public class Singleton {

    public static Singleton singleton;

    private Singleton() {
    }

    public static Singleton getInstance() {

        if(singleton == null) {
            synchronized (Singleton.class) {
                if(singleton == null) {
                    singleton = new Singleton();
                }
            }
        }
        return  singleton;
    }

    public void display() {
        System.out.println("display methods got called");
    }


    public static void main(String[] args) {
        Singleton instance = getInstance();
        instance.display();
    }
}
