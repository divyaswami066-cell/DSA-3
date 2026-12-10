public class A04_FindAllIndices {
    public static void main(String[] args) {
        int[] arr = {4, 2, 7, 2, 9, 2};
        int target = 2;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.print(i + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }
    }
}
