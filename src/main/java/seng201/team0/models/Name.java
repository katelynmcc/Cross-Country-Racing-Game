package seng201.team0.models;
/**
 * gets and sets the player's name. Used by NameService
 *
 * @author Katelyn
 */
public class Name {
    /** stores the player's name */
    private String name;
    /** gets player's name
     * @return name
     */
    public String getName() {
        return name;
    }
    /** sets player's name
     * @param name - the player's name
     */
    public void setName(String name) {
        this.name = name;
    }
}
