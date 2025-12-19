package dailyPratice;

import java.util.stream.IntStream;

public class CheckPrimeNoUsingSTreams {

    public static void main(String[] args) {
        Integer num = 17;
        boolean isPrime = isPrime(num);
        System.out.println("isPrime---"+isPrime);

    }

    public static boolean isPrime(Integer num) {
        if(num<=1) {
            return true;
        }

        return IntStream.rangeClosed(2, num/2).noneMatch(i -> num%i==0);
    }
}
