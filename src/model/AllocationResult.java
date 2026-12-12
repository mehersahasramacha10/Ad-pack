package model;

import java.util.List;

public class AllocationResult {

    private List<Campaign> selectedCampaigns;
    private int totalRevenue;
    private int totalCost;
    private long executionTime;

    public AllocationResult(
        List<Campaign> selectedCampaigns,
        int totalRevenue,
        int totalCost,
        long executionTime
    ) {
        this.selectedCampaigns = selectedCampaigns;
        this.totalRevenue = totalRevenue;
        this.totalCost = totalCost;
        this.executionTime = executionTime;
    }

    public List<Campaign> getSelectedCampaigns() {
        return selectedCampaigns;
    }

    public int getTotalRevenue() {
        return totalRevenue;
    }

    public int getTotalCost() {
        return totalCost;
    }

    public long getExecutionTime() {
        return executionTime;
    }
}