public class C2_20_TrappingRainWater {
    public static void main(String[] args) {
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int totalWater = 0;

        for (int i = 1; i < height.length - 1; i++) {
            int leftMaximum = height[i];
            int rightMaximum = height[i];

            for (int left = 0; left < i; left++) {
                if (height[left] > leftMaximum) {
                    leftMaximum = height[left];
                }
            }
            for (int right = i + 1; right < height.length; right++) {
                if (height[right] > rightMaximum) {
                    rightMaximum = height[right];
                }
            }

            totalWater += Math.min(leftMaximum, rightMaximum) - height[i];
        }

        System.out.println("Trapped rain water: " + totalWater);
    }
}
