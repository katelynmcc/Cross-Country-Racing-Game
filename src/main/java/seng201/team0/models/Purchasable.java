package seng201.team0.models;

/**
 * an interface used by any classes that are purchasable
 *
 * @author Katelyn
 */
public interface Purchasable {

    /**
     * charges the users bank the cost of the purchasable item, transfers ownership to them
     */
    void buy();

    /**
     * pays the users bank the sell price of the purchasable item, removes ownership
     */
    void sell();

    /**
     * getter for the description of the purchasable item
     * @return a string description of the item
     */
    String getDescription();
}
