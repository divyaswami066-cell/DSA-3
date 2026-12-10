public class RemoveDuplicates {
    public static void main(String[] args) {

        int[] arr = {10, 20, 10, 30, 20, 40};

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            boolean duplicate = false;

            for (int j = 0; j < i; j++) {

                if (arr[i] == arr[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}