public class C1_20_MajorityElement {
    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 2, 3, 2, 2};
        int candidate = 0;
        int count = 0;

        for (int value : arr) {
            if (count == 0) {
                candidate = value;
                count = 1;
            } else if (value == candidate) {
                count++;
            } else {
                count--;
            }
        }

        count = 0;
        for (int value : arr) {
            if (value == candidate) {
                count++;
            }
        }

        if (count > arr.length / 2) {
            System.out.println("Majority element: " + candidate);
        } else {
            System.out.println("No majority element");
        }
    }
}
