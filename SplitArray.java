public class SplitArray {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 3, 2, 1};
        int n = arr.length;

        int totalSum = 0;

        // Calculate total sum
        for (int i = 0; i < n; i++) {
            totalSum += arr[i];
        }

        int leftSum = 0;
        boolean found = false;

        // Check possible split positions
        for (int i = 0; i < n - 1; i++) {

            leftSum += arr[i];

            int rightSum = totalSum - leftSum;

            if (leftSum == rightSum) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}