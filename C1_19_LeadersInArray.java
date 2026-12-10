public class C1_19_LeadersInArray {
    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};
        int[] leadersInReverse = new int[arr.length];
        int count = 0;
        int maximumOnRight = Integer.MIN_VALUE;

        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] > maximumOnRight) {
                leadersInReverse[count++] = arr[i];
                maximumOnRight = arr[i];
            }
        }

        System.out.print("Leaders: ");
        for (int i = count - 1; i >= 0; i--) {
            System.out.print(leadersInReverse[i] + " ");
        }
    }
}
