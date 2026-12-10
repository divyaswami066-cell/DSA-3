public class C2_17_LongestConsecutiveSequence {
    private static boolean contains(int[] arr, int target) {
        for (int value : arr) {
            if (value == target) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};
        int longest = 0;

        for (int value : arr) {
            if (!contains(arr, value - 1)) {
                int length = 1;
                int next = value + 1;
                while (contains(arr, next)) {
                    length++;
                    next++;
                }
                if (length > longest) {
                    longest = length;
                }
            }
        }

        System.out.println("Longest consecutive sequence length: " + longest);
    }
}
