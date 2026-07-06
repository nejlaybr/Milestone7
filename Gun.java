package storefront;

import com.fasterxml.jackson.annotation.JsonTypeName;

/**
 * Represents a gun weapon.
 * Extends the Weapon class.
 *
 * @author Nejla Yber
 */

@JsonTypeName("gun")
public class Gun extends Weapon
{
    private int ammunition;

    /**
     * Default constructor for Jackson.
     */
    public Gun()
    {
        super();

    // Rest of your code...
    }

    /**
     * Creates a gun.
     *
     * @param name Product name
     * @param description Product description
     * @param price Product price
     * @param quantity Product quantity
     * @param damage Weapon damage
     * @param weaponType Weapon type
     * @param ammunition Ammunition count
     */
    public Gun(String name, String description,
               double price, int quantity,
               int damage,
               String weaponType,
               int ammunition)
    {
        super(name, description, price, quantity,
              damage, weaponType);

        this.ammunition = ammunition;
    }

    /**
     * Returns the ammunition count.
     *
     * @return Ammunition count
     */
    public int getAmmunition()
    {
        return ammunition;
    }

    /**
     * Sets the ammunition count.
     *
     * @param ammunition Ammunition count
     */
    public void setAmmunition(int ammunition)
    {
        this.ammunition = ammunition;
    }

    /**
     * Returns a string representation of the gun.
     *
     * @return Gun information
     */
    @Override
    public String toString()
    {
        return super.toString() +
               " Ammunition: " + ammunition;
    }
}