package model;

public class Campaign {

    private String id;
    private int cost;
    private int revenue;

    public Campaign(String id, int cost, int revenue) {
        this.id = id;
        this.cost = cost;
        this.revenue = revenue;
    }

    public String getId() {
        return id;
    }

    public int getCost() {
        return cost;
    }

    public int getRevenue() {
        return revenue;
    }
}