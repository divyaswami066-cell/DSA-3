public class A02_SwapFirstAndLast {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        if (arr.length > 1) {
            int temp = arr[0];
            arr[0] = arr[arr.length - 1];
            arr[arr.length - 1] = temp;
        }

        for (int value : arr) {
            System.out.print(value + " ");
        }
    }
}
