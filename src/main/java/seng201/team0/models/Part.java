package seng201.team0.models;

import seng201.team0.services.ShopService;

import java.util.Random;

public class Part { /* edit later based on what is decided */
    private boolean owned = false; /* added owned and set to false by default*/
    private String name;
    private int cost;
    private int sellPrice; /* changed to int and handle further down*/
    private static final int[] COST = {50, 100, 175, 250, 300, 400};
    private String description;
    private double improvingValue;
    private String carFeature;
    /*for upgrading cars*/
    private int amountOwned;
    private boolean removed = false;
    private int amountLeft =  5;
    private int counter = 0;
    private  boolean blocked = false;
    public Part(String name, String carFeature, double improvingValue) {
        Random random = new Random();
        this.carFeature = carFeature;
        this.name = name;
        this.improvingValue = improvingValue;
        this.cost = COST[random.nextInt(COST.length)];
        this.amountOwned = getAmountOwned();
        setDescription(name);
        System.out.println(description);

    }
/* added buy and sell to part*/
    public void buy() {
        this.amountOwned += 1;
        addOwnedPart(this);
        removeUnownedPart(this);
        this.amountLeft -= 1;
        checkAmount(this);
        //should change car status in default to "Owned" and add the car to the RaceManager ownedCars list
    }

    public void sell() {
        this.owned = false;
        removeOwnedPart(this);
        addUnownedPart(this);
        this.amountLeft += 1;
        //should change car status to unowned and remove the car from the RaceManager ownedCars list
    }
    public void use() { /*handles upgrading a car*/
        this.amountOwned -= 1;

        removeOwnedPart(this);
    }
    public void checkAmount(Part part){
        if (!removed && amountLeft > 0) {
            ShopService.getUnownedParts().remove(part);
            System.out.println(amountLeft);
            System.out.println(ShopService.getUnownedParts());

            counter +=1;
            if (counter == 5) {
                removed = true;
            }

        } else if (removed && amountLeft == 1) {
            ShopService.getUnownedParts().add(part);
            removed = false;
        } else {
            blocked = true;
        }
    }

    public boolean getBlocked (){
        return blocked;
    }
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
    public void setDescription(String partName) {
        switch (partName) {
            case "Suspension":
                this.description = String.format("The %s is a part that will improve your cars' reliability by a " +
                        "small amount, resulting in a reduced risk of breaking down", name);
                break;
            case "Fuel Tank":
                this.description = String.format("The %s is a part that will improve your cars' travel-able distance " +
                        "by %s kilometres.", name, improvingValue);
                break;
            case "Turbo Boost":
                this.description = String.format("The %s is a part that will improve your cars' top speed " +
                        "by %s kilometres an hour.", name, improvingValue);
                break;
            case "Tires":
                this.description = String.format("The %s are parts that will improve your cars' handling by a noticeable " +
                        "amount, making it easier to steer with accuracy", name);
                break;
        }
    }

    public String getDescription() {
        return description;
    }

    public String getPartFeature() {
        return carFeature;
    }

    public double getImprovingValue() {
        return improvingValue;
    }
    /*added: isOwned, list adders and removers, sellPrice handling*/
    public int getAmountOwned() {
        return amountOwned;
    }
    public static void addUnownedPart(Part part) {
        ShopService.getUnownedParts().add(part);
    }

    public static void removeUnownedPart(Part part) {
        ShopService.getUnownedParts().remove(part);
    }

    public static void addOwnedPart(Part part) {
        ShopService.getOwnedParts().add(part);
    }

    public static void removeOwnedPart(Part part) {
        ShopService.getOwnedParts().remove(part);
    }
    public int getSellPrice() {
        sellPrice = (int) (cost * 0.7);
        return sellPrice;
    }

}
