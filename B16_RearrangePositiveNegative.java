public class B16_RearrangePositiveNegative {
    public static void main(String[] args) {
        int[] arr = {1, -2, 3, -4, -5, 6, 0};
        int[] nonNegative = new int[arr.length];
        int[] negative = new int[arr.length];
        int nonNegativeCount = 0;
        int negativeCount = 0;

        for (int value : arr) {
            if (value < 0) {
                negative[negativeCount++] = value;
            } else {
                nonNegative[nonNegativeCount++] = value;
            }
        }

        boolean startWithNegative = arr.length > 0 && arr[0] < 0;
        int negativeIndex = 0;
        int nonNegativeIndex = 0;
        int outputIndex = 0;

        while (negativeIndex < negativeCount && nonNegativeIndex < nonNegativeCount) {
            if (startWithNegative) {
                arr[outputIndex++] = negative[negativeIndex++];
                arr[outputIndex++] = nonNegative[nonNegativeIndex++];
            } else {
                arr[outputIndex++] = nonNegative[nonNegativeIndex++];
                arr[outputIndex++] = negative[negativeIndex++];
            }
        }

        while (negativeIndex < negativeCount) {
            arr[outputIndex++] = negative[negativeIndex++];
        }
        while (nonNegativeIndex < nonNegativeCount) {
            arr[outputIndex++] = nonNegative[nonNegativeIndex++];
        }

        for (int value : arr) {
            System.out.print(value + " ");
        }
    }
}
