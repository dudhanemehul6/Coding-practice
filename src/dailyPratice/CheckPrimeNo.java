package dailyPratice;

import java.util.stream.IntStream;

public class CheckPrimeNo {

    public static void main(String[] args) {
        Integer num = 25;

       if(isPrime(num)) {
           System.out.println("No. is prime");
       } else {
           System.out.println("no.is not prime");
       }
    }

    public static boolean isPrime(Integer num) {
        for(int i =2; i<=num/2; i++) {
            if(num%i==0) {
                return false;
            }
        }
        return true;
    }
}
