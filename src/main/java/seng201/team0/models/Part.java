package seng201.team0.models;

import seng201.team0.services.ShopService;

import java.util.Random;

/**
 * a Part class that is used to improve attributes of a car. Can be bought and sold
 *
 * @author Katelyn and Hannah
 */
public class Part {
    /// name of the part. used for visual
    private String name;
    ///  how much the price will cost to purchase, used to calculate sell price
    private int cost;
    /// set of possible part prices
    private static final int[] COST = {680, 750, 815, 945, 1000, 1250};
    /// description of part, is a compilation of what the part is called, what it affects, and by how much
    private String description;
    /// how much the part improves a car attribute by
    private final double improvingValue;
    ///  wha feature of the car it affects
    private final String carFeature;
    /// amount of this part owned
    private int amountOwned;
    /// string of the filepath to the image
    private final String partImage;

    // https://www.vecteezy.com/vector-art/55931848-shockbreaker-for-bike-with-orange-color - suspension image attribution required
    // https://www.vecteezy.com/vector-art/7978606-vector-car-turbocharger-with-rotor-fan-isolated-on-white-background-realistic-metal-engine-turbine-icon-turbo-superchardger-for-service-or-engineering - attribution required
    // https://creazilla.com/media/clipart/7772711/car-tire-wheel
    // https://creazilla.com/media/clipart/27347/red-gas-can
    // https://creazilla.com/media/clipart/28073/red-metal-toolbox
    // https://creazilla.com/media/clipart/75440/toolbox

    /**
     * constructor of a Part
     *
     * @param name string name of the part
     * @param carFeature which attribute of a car the part affects
     * @param improvingValue how much the part affects a car attribute by
     * @param imageURL the filepath of the image
     */
    public Part(String name, String carFeature, double improvingValue, String imageURL) {
        Random random = new Random();
        this.carFeature = carFeature;
        this.name = name;
        this.improvingValue = improvingValue;
        this.cost = COST[random.nextInt(COST.length)];
        this.amountOwned = getAmountOwned();
        this.partImage = imageURL;
        setDescription(name);
    }

    /**
     * adds to the number and collections of this part owned
     */
    public void buy() {
        amountOwned += 1;
        ShopService.setMoney(ShopService.getMoney() - this.getCost());
        ShopService.getOwnedParts().add(this);
        ShopService.getUnownedParts().remove(this);
    }

    /**
     * takes away from the number of this part owned
     */
    public void sell() {
        amountOwned -= 1;
        ShopService.setMoney(ShopService.getMoney() + this.getSellPrice());
        ShopService.getOwnedParts().remove(this);
        ShopService.getUnownedParts().add(this);
    }

    /**
     * installs this part on a car, so it is no longer owned
     */
    public void use() {
        amountOwned -= 1;
        ShopService.getOwnedParts().remove(this);}

    /**
     * getter for the part image filepath
     * @return string of the image filepath
     */
    public String getImageURL() {return partImage;}

    /**
     * getter for the cost of the part
     * @return integer price of the part
     */
    public int getCost() {return cost;}

    /**
     * getter for the part name
     * @return string part name
     */
    public String getName() {return name;}

    /**
     * setter for the part name - used for testing
     * @param name string name of the part
     */
    public void setName(String name) {this.name = name;}

    /**
     * setter for the description of the part, based on what it is called
     * @param partName string name
     */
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

    /**
     * getter for the part description
     * @return string part description
     */
    public String getDescription() {return description;}

    /**
     * getter for the feature of a car the part will enhance
     * @return string enhanced feature
     */
    public String getPartFeature() {return carFeature;}

    /**
     * getter for the amount a part will improve a car feature by
     * @return integer amount the car attribute will improve by
     */
    public double getImprovingValue() {return improvingValue;}

    /**
     * getter for the number of parts of this part type the player owns
     * @return integer number of parts owned
     */
    public int getAmountOwned() {return amountOwned;}

    /**
     * getter for the sellPrice of the part, calculates it as 70% of the buy price
     * @return integer how much the player will gain by selling this part
     */
    public int getSellPrice() {return (int) (cost * 0.7);}

    /**
     * setter for the cost of the part when buying
     * @param price integer monetary value of the part
     */
    public void setCost(int price) {this.cost = price;}

}
