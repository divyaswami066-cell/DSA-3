import java.util.HashMap;

public class LargeSum {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 1, 1, 1, 1};
        int k = 4;

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            if (sum == k) {
                maxLength = i + 1;
            }

            int required = sum - k;

            if (map.containsKey(required)) {

                int length = i - map.get(required);

                if (length > maxLength) {
                    maxLength = length;
                }
            }

            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        System.out.println("Longest Length: " + maxLength);
    }
}