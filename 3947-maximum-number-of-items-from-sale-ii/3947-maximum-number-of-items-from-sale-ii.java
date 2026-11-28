import java.util.Arrays;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int minPrice = Integer.MAX_VALUE;
        int maxFactor = 0;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // 1. Frequency of each factor
        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        // 2. Sieve to count total items whose factor is a multiple of f
        int[] totalMultiples = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (freq[f] == 0) continue;
            for (int m = f; m <= maxFactor; m += f) {
                totalMultiples[f] += freq[m];
            }
        }

        // 3. Build {price, validMultiples} pairs (subtract 1 to exclude self i == j)
        int[][] bundles = new int[n][2];
        for (int i = 0; i < n; i++) {
            bundles[i][0] = items[i][1];
            bundles[i][1] = totalMultiples[items[i][0]] - 1;
        }

        // 4. Sort by price ascending and greedily buy 2-item bundles
        Arrays.sort(bundles, (a, b) -> Integer.compare(a[0], b[0]));

        long totalItems = 0;
        long remBudget = budget;

        for (int[] b : bundles) {
            int price = b[0];
            int maxCopies = b[1];

            if (price > 2L * minPrice) {
                break;
            }

            long canBuy = Math.min((long) maxCopies, remBudget / price);
            totalItems += canBuy * 2;
            remBudget -= canBuy * price;
        }

        // 5. Spend remaining budget on the cheapest single item
        totalItems += remBudget / minPrice;

        return (int) totalItems;
    }
}