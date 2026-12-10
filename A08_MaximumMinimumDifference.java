public class A08_MaximumMinimumDifference {
    public static void main(String[] args) {
        int[] arr = {12, 4, 27, 8, 19};

        if (arr.length == 0) {
            System.out.println("Array is empty");
            return;
        }

        int minimum = arr[0];
        int maximum = arr[0];
        for (int value : arr) {
            if (value < minimum) {
                minimum = value;
            }
            if (value > maximum) {
                maximum = value;
            }
        }

        System.out.println("Difference: " + (maximum - minimum));
    }
}
