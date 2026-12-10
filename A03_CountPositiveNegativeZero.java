public class A03_CountPositiveNegativeZero {
    public static void main(String[] args) {
        int[] arr = {-4, 0, 7, -2, 0, 5};
        int positive = 0;
        int negative = 0;
        int zero = 0;

        for (int value : arr) {
            if (value > 0) {
                positive++;
            } else if (value < 0) {
                negative++;
            } else {
                zero++;
            }
        }

        System.out.println("Positive: " + positive);
        System.out.println("Negative: " + negative);
        System.out.println("Zero: " + zero);
    }
}
