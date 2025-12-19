package mcardInterviewPractice;

public class fibonacciUsingRecursion {

    public static void main(String[] args) {

        for (int i=0; i<=10; i++) {
            System.out.println(fibo(i) + " ");
        }
    }

    public static int fibo(int num) {
        if(num<=1) {
            return num;
        }
        return fibo(num - 1) + fibo(num - 2);
    }
}
