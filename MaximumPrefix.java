public class MaximumPrefix {
    public static void main(String[] args) {

        int[] arr = {2, 4, -1, 5, -3};
        int n = arr.length;

        int sum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            sum = sum + arr[i];

            if (sum > maxSum) {
                maxSum = sum;
            }
        }

        System.out.println("Maximum Prefix Sum: " + maxSum);
    }
}