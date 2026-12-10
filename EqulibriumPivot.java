public class EqulibriumPivot {
    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 1, 5, 2, 2};
        int len = arr.length;
        int Pivot = -1;

        for (int k = 0; k < len; k++) {

            int leftsum = 0;
            int rightsum = 0;

            Pivot = k;

            for (int i = 0; i < len; i++) {

                if (i < Pivot) {
                    leftsum = leftsum + arr[i];

                } else if (i > Pivot) {
                    rightsum = rightsum + arr[i];
                }
            }

            if (leftsum == rightsum) {
                System.out.println("Index: " + Pivot);
                System.out.println("Pivot Element: " + arr[Pivot]);
                break;
            }
        }
    }
}