
public class M8 {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};
        int n = arr.length;

        int index = 2;
        int newValue = 100;

        // Update array element
        arr[index] = newValue;

        int[] prefix = new int[n];

        // Rebuild prefix sum
        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        // Print updated prefix array
        for (int i = 0; i < n; i++) {
            System.out.print(prefix[i] + " ");
        }
    }
}
