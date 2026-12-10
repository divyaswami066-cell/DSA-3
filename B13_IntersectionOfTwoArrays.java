public class B13_IntersectionOfTwoArrays {
    public static void main(String[] args) {
        int[] first = {1, 2, 2, 3, 4};
        int[] second = {2, 2, 4, 6};
        System.out.print("Distinct intersection: ");

        for (int i = 0; i < first.length; i++) {
            boolean alreadyPrinted = false;
            for (int previous = 0; previous < i; previous++) {
                if (first[previous] == first[i]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted) {
                for (int value : second) {
                    if (first[i] == value) {
                        System.out.print(first[i] + " ");
                        break;
                    }
                }
            }
        }
    }
}
