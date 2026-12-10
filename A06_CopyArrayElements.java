public class A06_CopyArrayElements {
    public static void main(String[] args) {
        int[] source = {5, 10, 15, 20};
        int[] copy = new int[source.length];

        for (int i = 0; i < source.length; i++) {
            copy[i] = source[i];
        }

        for (int value : copy) {
            System.out.print(value + " ");
        }
    }
}
