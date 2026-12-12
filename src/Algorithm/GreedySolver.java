package algorithm;

import java.util.*;
import model.Campaign;
import model.AllocationResult;

public class GreedySolver {

    public AllocationResult solve(
        List<Campaign> campaigns,
        int budget
    ) {

        // Start measuring execution time
        long start = System.nanoTime();

        // Make a copy of the original list
        List<Campaign> list = new ArrayList<>(campaigns);

        // Sort campaigns by revenue-to-cost ratio
        list.sort((a, b) ->
            Double.compare(
                (double) b.getRevenue() / b.getCost(),
                (double) a.getRevenue() / a.getCost()
            )
        );

        // Initialize variables
        int remainingBudget = budget;
        int totalRevenue = 0;
        int totalCost = 0;

        List<Campaign> selected = new ArrayList<>();

        // Select campaigns that fit the budget
        for (Campaign c : list) {

            if (c.getCost() <= remainingBudget) {

                selected.add(c);

                remainingBudget -= c.getCost();

                totalCost += c.getCost();

                totalRevenue += c.getRevenue();
            }
        }

        // Calculate execution time
        long end = System.nanoTime();

        long executionTime = end - start;

        // Return final result
        return new AllocationResult(
            selected,
            totalRevenue,
            totalCost,
            executionTime
        );
    }
}