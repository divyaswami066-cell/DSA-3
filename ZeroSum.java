import java.util.HashSet;

public class ZeroSum{
    public static void main(String[] args) {

        int[] arr = {4, 2, -3, 1, 6};

        HashSet<Integer> set = new HashSet<>();

        int sum = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            if (sum == 0 || set.contains(sum)) {
                found = true;
                break;
            }

            set.add(sum);
        }

        if (found) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}