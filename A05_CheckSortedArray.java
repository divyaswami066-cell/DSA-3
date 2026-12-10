public class A05_CheckSortedArray {
    public static void main(String[] args) {
        int[] arr = {1, 3, 3, 7, 9};
        boolean sorted = true;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                sorted = false;
                break;
            }
        }

        System.out.println(sorted ? "Array is sorted" : "Array is not sorted");
    }
}
