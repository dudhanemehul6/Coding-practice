package mcardInterviewPractice;

public class fibonaciSeries {

    public static void main(String[] args) {
        // 0 1 1 2 3 5 8 13    a =1 , b = 1 next =
        int a = 0;
        int b = 1;
        while (a<=100){
            System.out.println(a + " ");
            int next = a + b; // 1
            a = b;
            b = next;
        }
    }
}
