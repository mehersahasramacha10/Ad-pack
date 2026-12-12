package algorithm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.Campaign;
import model.AllocationResult;

public class KnapsackSolver {

    public AllocationResult solve(
            List<Campaign> campaigns, int budget) {

        long start = System.nanoTime();

        int n = campaigns.size();

        // Step 1: Create DP table
        int[][] dp = new int[n + 1][budget + 1];

        // Step 2: Fill DP table
        for (int i = 1; i <= n; i++) {

            Campaign c = campaigns.get(i - 1);

            int cost = c.getCost();
            int revenue = c.getRevenue();

            for (int w = 0; w <= budget; w++) {

                if (cost <= w) {

                    dp[i][w] = Math.max(
                        dp[i - 1][w],
                        revenue + dp[i - 1][w - cost]
                    );

                } else {

                    dp[i][w] = dp[i - 1][w];

                }
            }
        }

        // Step 3: Find selected campaigns
        List<Campaign> selected = new ArrayList<>();

        int w = budget;

        for (int i = n; i > 0; i--) {

            if (dp[i][w] != dp[i - 1][w]) {

                Campaign c = campaigns.get(i - 1);

                selected.add(c);

                w = w - c.getCost();
            }
        }

        // Restore original campaign order
        Collections.reverse(selected);

        // Step 4: Calculate total cost
        int totalCost = 0;

        for (Campaign c : selected) {
            totalCost += c.getCost();
        }

        // Step 5: Get maximum revenue
        int totalRevenue = dp[n][budget];

        long end = System.nanoTime();

        long executionTime = end - start;

        // Step 6: Return result
        return new AllocationResult(
            selected,
            totalRevenue,
            totalCost,
            executionTime
        );
    }
}