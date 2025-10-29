
class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i - 1] < prices[i]) {
                profit += prices[i] - prices[i - 1];
            }
        }
        return profit;
    }
}

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Example test cases
        int[] prices1 = {7, 1, 5, 3, 6, 4};
        int[] prices2 = {1, 2, 3, 4, 5};
        int[] prices3 = {7, 6, 4, 3, 1};

        System.out.println("Max profit for [7,1,5,3,6,4]: " + solution.maxProfit(prices1)); // Expected: 7
        System.out.println("Max profit for [1,2,3,4,5]: " + solution.maxProfit(prices2));   // Expected: 4
        System.out.println("Max profit for [7,6,4,3,1]: " + solution.maxProfit(prices3));   // Expected: 0
    }
}