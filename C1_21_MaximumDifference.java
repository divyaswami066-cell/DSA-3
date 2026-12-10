public class C1_21_MaximumDifference {
    public static void main(String[] args) {
        int[] arr = {2, 3, 10, 6, 4, 8, 1};

        if (arr.length < 2) {
            System.out.println("At least two elements are required");
            return;
        }

        int minimumSoFar = arr[0];
        int maximumDifference = arr[1] - arr[0];

        for (int i = 1; i < arr.length; i++) {
            int difference = arr[i] - minimumSoFar;
            if (difference > maximumDifference) {
                maximumDifference = difference;
            }
            if (arr[i] < minimumSoFar) {
                minimumSoFar = arr[i];
            }
        }

        System.out.println("Maximum difference: " + maximumDifference);
    }
}
