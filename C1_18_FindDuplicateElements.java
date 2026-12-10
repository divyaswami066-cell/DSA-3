public class C1_18_FindDuplicateElements {
    public static void main(String[] args) {
        int[] arr = {4, 2, 7, 2, 4, 4, 9};
        System.out.print("Duplicate elements: ");

        for (int i = 0; i < arr.length; i++) {
            boolean alreadyPrinted = false;
            for (int previous = 0; previous < i; previous++) {
                if (arr[previous] == arr[i]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        System.out.print(arr[i] + " ");
                        break;
                    }
                }
            }
        }
    }
}
