public class LeftRightSum {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int n = arr.length;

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

            System.out.println(
                "Index: " + i +
                " Left: " + leftSum +
                " Right: " + rightSum
            );
        }
    }
}