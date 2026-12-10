public class C2_25_RearrangeArrayByIndex {
    public static void main(String[] args) {
        int[] arr = {2, 0, 1};
        int[] rearranged = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0 || arr[i] >= arr.length) {
                System.out.println("Each value must be a valid array index");
                return;
            }
            rearranged[arr[i]] = i;
        }

        for (int value : rearranged) {
            System.out.print(value + " ");
        }
    }
}
