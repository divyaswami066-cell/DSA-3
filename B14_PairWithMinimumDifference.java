public class B14_PairWithMinimumDifference {
    public static void main(String[] args) {
        int[] arr = {8, 1, 5, 12, 4};

        if (arr.length < 2) {
            System.out.println("At least two elements are required");
            return;
        }

        long minimumDifference = Long.MAX_VALUE;
        int first = arr[0];
        int second = arr[1];

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                long difference = Math.abs((long) arr[i] - arr[j]);
                if (difference < minimumDifference) {
                    minimumDifference = difference;
                    first = arr[i];
                    second = arr[j];
                }
            }
        }

        System.out.println("Pair: " + first + ", " + second);
        System.out.println("Difference: " + minimumDifference);
    }
}
