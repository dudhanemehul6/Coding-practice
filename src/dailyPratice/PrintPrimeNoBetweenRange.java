package dailyPratice;

public class PrintPrimeNoBetweenRange {

    public static void main(String[] args) {

        for(int i =1; i<=100; i++) {
            if(isPrime(i)) {
                System.out.println("prime no----"+i);
            }
        }
    }

    public static boolean isPrime(Integer num) {
        if(num<=1) {
            return true;
        }
        for(int i=2; i<=num/2; i++) {
            if(num%i==0) {
                return false;
            }
        }
        return true;
    }
}
