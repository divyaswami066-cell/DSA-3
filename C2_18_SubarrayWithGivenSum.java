public class C2_18_SubarrayWithGivenSum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 7, 5};
        int target = 12;
        int start = 0;
        int sum = 0;
        boolean found = false;

        for (int end = 0; end < arr.length; end++) {
            sum += arr[end];

            while (sum > target && start <= end) {
                sum -= arr[start++];
            }

            if (sum == target) {
                System.out.println("Subarray indices: " + start + " to " + end);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No subarray found");
        }
    }
}
