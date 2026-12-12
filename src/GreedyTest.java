import java.util.*;
import model.Campaign;
import model.AllocationResult;
import algorithm.GreedySolver;

public class GreedyTest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of campaigns: ");
        int n = sc.nextInt();

        List<Campaign> campaigns = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println("Enter campaign " + (i + 1) + " ID, cost and revenue:");
            String id = sc.next();
            int cost = sc.nextInt();
            int revenue = sc.nextInt();

            campaigns.add(new Campaign(id, cost, revenue));
        }

        System.out.print("Enter total budget: ");
        int budget = sc.nextInt();

        GreedySolver solver = new GreedySolver();
        AllocationResult result = solver.solve(campaigns, budget);

        System.out.println("\nSelected campaigns:");
        for (Campaign c : result.getSelectedCampaigns()) {
            System.out.println(c.getId());
        }

        System.out.println("Total cost: " + result.getTotalCost());
        System.out.println("Total revenue: " + result.getTotalRevenue());
        System.out.println("Execution time: " + result.getExecutionTime() + " ns");

        sc.close();
    }
}