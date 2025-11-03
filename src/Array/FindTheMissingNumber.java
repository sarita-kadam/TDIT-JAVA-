package Array;

public class FindTheMissingNumber {

    public static void main(String[] args) {

        // 6=n / 17=sum / totalsum=21

        int[] arr = {1, 2 , 3, 5, 6 };
        int n = arr.length + 1; // total numbers should be 6 (1 to 6)

        int totalsum = n * (n + 1) / 2;
        int arraysum = 0;

        for (int num : arr) {
            arraysum += num;
        }

        int missing_number = totalsum - arraysum;

        System.out.println("missing number is " + missing_number);
    }
}
