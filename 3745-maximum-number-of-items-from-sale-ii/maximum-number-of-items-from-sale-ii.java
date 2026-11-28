class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        // Step 1: Count items having each factor
        int[] countFactor = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;
        int maxFactor = 0;
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            countFactor[factor]++;
            minPrice = Math.min(minPrice, price);
            maxFactor = Math.max(maxFactor, factor);
        }
        // Step 2: Calculate the number of free items
        // that each factor can unlock
        int[] gain = new int[maxFactor + 1];
        for (int factor = 1; factor <= maxFactor; factor++) {
            for (int j = factor; j <= maxFactor; j += factor) {
                gain[factor] += countFactor[j];
            }
            // Exclude the item itself
            gain[factor]--;
        }
        // Step 3: Store all useful boosted purchases
        // Each boosted purchase gives 2 items
        List<int[]> boosted = new ArrayList<>();
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            // A boosted purchase is useful only when
            // its price is at most twice the minimum price
            if (gain[factor] > 0 && price <= 2L * minPrice) {
                boosted.add(new int[]{price, gain[factor]});
            }
        }
        // Step 4: Sort boosted purchases by increasing price
        boosted.sort((a, b) -> Integer.compare(a[0], b[0]));
        long ans = 0;
        long remainingBudget = budget;
        // Step 5: Greedily purchase boosted copies
        for (int[] item : boosted) {
            int price = item[0];
            int available = item[1];
            long count = Math.min(available, remainingBudget / price);
            ans += count * 2;
            remainingBudget -= count * price;
        }
        // Step 6: Spend the remaining budget on
        // normal copies of the cheapest item
        ans += remainingBudget / minPrice;
        return (int) ans;
    }
}