public class C2_19_MaximumProductSubarray {
    public static void main(String[] args) {
        int[] arr = {2, 3, -2, 4};
        int maximumEndingHere = arr[0];
        int minimumEndingHere = arr[0];
        int maximumProduct = arr[0];

        for (int i = 1; i < arr.length; i++) {
            int value = arr[i];
            if (value < 0) {
                int temp = maximumEndingHere;
                maximumEndingHere = minimumEndingHere;
                minimumEndingHere = temp;
            }

            maximumEndingHere = Math.max(value, maximumEndingHere * value);
            minimumEndingHere = Math.min(value, minimumEndingHere * value);
            maximumProduct = Math.max(maximumProduct, maximumEndingHere);
        }

        System.out.println("Maximum subarray product: " + maximumProduct);
    }
}
