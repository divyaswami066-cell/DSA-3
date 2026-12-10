public class C2_23_FirstNonRepeatingElement {
    public static void main(String[] args) {
        int[] arr = {9, 4, 9, 6, 7, 4};
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            boolean repeats = false;
            for (int j = 0; j < arr.length; j++) {
                if (i != j && arr[i] == arr[j]) {
                    repeats = true;
                    break;
                }
            }

            if (!repeats) {
                System.out.println("First non-repeating element: " + arr[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeating element");
        }
    }
}
