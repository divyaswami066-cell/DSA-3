public class B12_UnionOfTwoArrays {
    public static void main(String[] args) {
        int[] first = {1, 2, 2, 3};
        int[] second = {3, 4, 4, 5};
        int[] union = new int[first.length + second.length];
        int size = 0;

        for (int value : first) {
            boolean exists = false;
            for (int i = 0; i < size; i++) {
                if (union[i] == value) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                union[size++] = value;
            }
        }

        for (int value : second) {
            boolean exists = false;
            for (int i = 0; i < size; i++) {
                if (union[i] == value) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                union[size++] = value;
            }
        }

        for (int i = 0; i < size; i++) {
            System.out.print(union[i] + " ");
        }
    }
}
