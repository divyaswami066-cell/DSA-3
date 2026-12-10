public class MinDiff {
    public static void main(String[] args) {

        int[] arr = {1, 3, 2, 4, 5};
        int n = arr.length;

        int minDiff = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < n; i++) {

            int leftSum = 0;
            int rightSum = 0;

            // Calculate left sum
            for (int j = 0; j < i; j++) {
                leftSum += arr[j];
            }

            // Calculate right sum
            for (int j = i + 1; j < n; j++) {
                rightSum += arr[j];
            }

            int diff = Math.abs(leftSum - rightSum);

            if (diff < minDiff) {
                minDiff = diff;
                minIndex = i;
            }
        }

        System.out.println("Index: " + minIndex);
        System.out.println("Minimum Difference: " + minDiff);
    }
}