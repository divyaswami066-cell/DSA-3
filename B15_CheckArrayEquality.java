public class B15_CheckArrayEquality {
    public static void main(String[] args) {
        int[] first = {1, 2, 3, 4};
        int[] second = {1, 2, 3, 4};
        boolean equal = first.length == second.length;

        for (int i = 0; equal && i < first.length; i++) {
            if (first[i] != second[i]) {
                equal = false;
            }
        }

        System.out.println(equal ? "Arrays are equal" : "Arrays are not equal");
    }
}
