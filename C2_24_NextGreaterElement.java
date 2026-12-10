public class C2_24_NextGreaterElement {
    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 25};

        for (int i = 0; i < arr.length; i++) {
            int nextGreater = -1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[i]) {
                    nextGreater = arr[j];
                    break;
                }
            }
            System.out.println(arr[i] + " -> " + nextGreater);
        }
    }
}
