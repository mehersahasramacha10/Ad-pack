import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

import model.Campaign;
import model.AllocationResult;
import algorithm.KnapsackSolver;

public class KnapsackTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== KNAPSACK DP TEST =====");

        // Enter total budget
        System.out.print("Enter total budget: ");
        int budget = sc.nextInt();

        // Enter number of campaigns
        System.out.print("Enter number of campaigns: ");
        int n = sc.nextInt();

        if (budget < 0 || n < 0) {
            System.out.println("Invalid input!");
            sc.close();
            return;
        }

        List<Campaign> campaigns = new ArrayList<>();

        // Enter campaign details
        for (int i = 1; i <= n; i++) {

            System.out.println("\nCampaign " + i);

            System.out.print("Enter Campaign ID: ");
            String id = sc.next();

            System.out.print("Enter Campaign Cost: ");
            int cost = sc.nextInt();

            System.out.print("Enter Campaign Revenue: ");
            int revenue = sc.nextInt();

            if (cost < 0 || revenue < 0) {
                System.out.println("Cost and revenue cannot be negative!");
                sc.close();
                return;
            }

            campaigns.add(new Campaign(id, cost, revenue));
        }

        // Call Knapsack DP algorithm
        KnapsackSolver solver = new KnapsackSolver();

        AllocationResult result =
                solver.solve(campaigns, budget);

        // Display result
        System.out.println("\n===== OPTIMAL DP RESULT =====");

        System.out.println("Selected Campaigns:");

        if (result.getSelectedCampaigns().isEmpty()) {
            System.out.println("No campaigns selected.");
        } else {
            for (Campaign c : result.getSelectedCampaigns()) {
                System.out.println(
                    c.getId() +
                    " | Cost: " + c.getCost() +
                    " | Revenue: " + c.getRevenue()
                );
            }
        }

        System.out.println("-----------------------------");
        System.out.println("Total Cost: " + result.getTotalCost());
        System.out.println("Maximum Revenue: " + result.getTotalRevenue());
        System.out.println("Execution Time: " +
                result.getExecutionTime() + " nanoseconds");

        sc.close();
    }
}