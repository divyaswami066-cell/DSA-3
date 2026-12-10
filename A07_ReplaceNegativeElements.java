public class A07_ReplaceNegativeElements {
    public static void main(String[] args) {
        int[] arr = {3, -2, 0, -8, 5};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                arr[i] = 0;
            }
        }

        for (int value : arr) {
            System.out.print(value + " ");
        }
    }
}
