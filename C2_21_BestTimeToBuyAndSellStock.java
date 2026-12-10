public class C2_21_BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        int minimumPrice = Integer.MAX_VALUE;
        int maximumProfit = 0;

        for (int price : prices) {
            if (price < minimumPrice) {
                minimumPrice = price;
            } else if (price - minimumPrice > maximumProfit) {
                maximumProfit = price - minimumPrice;
            }
        }

        System.out.println("Maximum profit: " + maximumProfit);
    }
}
