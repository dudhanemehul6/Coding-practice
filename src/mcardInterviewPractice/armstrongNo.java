package mcardInterviewPractice;

public class armstrongNo {

    public static void main(String[] args) {
        Integer num = 153;
        if (isAramstrong(num)) {
            System.out.println("armstrong");
        }  else {
            System.out.println("not armstorng");
        }

    }

    public static boolean isAramstrong(Integer num) {
        Integer originalNum = num;
        Integer sum = 0;
        while (num!=0) {
            int digit = num % 10; // 3 5
            sum = sum + digit * digit * digit; // 27 + 125 + 1
            num = num / 10; // 15 1
        }

        if(originalNum.equals(sum)) {
           return true;
        }
        return false;
    }

}
