package seng201.team0.models;

public class Part { /* edit later based on what is decided */
    private String name;
    private int cost;
    private String description;

    public int getCost() {
        return cost;
    }
    public void setCost(int cost) {
        this.cost = cost;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public static void main(String[] args) {
        Part part = new Part();
        part.setName("Some Part");
        part.setCost(100);
        part.setDescription("Some description");
        System.out.println(part.getName());
        System.out.println(part.getDescription());
        System.out.println(part.getCost());
    }
}
