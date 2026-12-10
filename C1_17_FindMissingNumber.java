public class C1_17_FindMissingNumber {
    public static void main(String[] args) {
        int n = 6;
        int[] arr = {1, 2, 4, 5, 6};
        long expectedSum = (long) n * (n + 1) / 2;
        long actualSum = 0;

        for (int value : arr) {
            actualSum += value;
        }

        System.out.println("Missing number: " + (expectedSum - actualSum));
    }
}
