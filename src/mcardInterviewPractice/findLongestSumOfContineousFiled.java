package mcardInterviewPractice;

public class findLongestSumOfContineousFiled {

    public static void main(String[] args) {
        Integer[] array = {1,-1,-2,3,-17,1,-2,4,1};
        Integer maxum = array[0];
        Integer currentSum = 0;
        for(int i=0; i<=array.length-1; i++) {
            currentSum = currentSum + array[i];
            if (currentSum>maxum) {
                maxum = currentSum;
            }
            if(currentSum<0) {
                currentSum = 0;
            }
        }
        System.out.println(maxum);
    }
}
