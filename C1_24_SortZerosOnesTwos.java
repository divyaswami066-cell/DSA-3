public class C1_24_SortZerosOnesTwos {
    public static void main(String[] args) {
        int[] arr = {2, 0, 1, 2, 1, 0, 2, 1};
        int low = 0;
        int middle = 0;
        int high = arr.length - 1;

        while (middle <= high) {
            if (arr[middle] == 0) {
                int temp = arr[low];
                arr[low] = arr[middle];
                arr[middle] = temp;
                low++;
                middle++;
            } else if (arr[middle] == 1) {
                middle++;
            } else if (arr[middle] == 2) {
                int temp = arr[middle];
                arr[middle] = arr[high];
                arr[high] = temp;
                high--;
            } else {
                System.out.println("Array can contain only 0, 1, and 2");
                return;
            }
        }

        for (int value : arr) {
            System.out.print(value + " ");
        }
    }
}
