package storefront;

import com.fasterxml.jackson.annotation.JsonTypeName;

/**
 * Represents a sword weapon.
 * Extends the Weapon class.
 *
 * @author Nejla Yber
 */

@JsonTypeName("sword")
public class Sword extends Weapon
{
    private double bladeLength;

    /**
     * Default constructor for Jackson.
     */
    public Sword()
    {
        super();
    }

    /**
     * Creates a sword.
     *
     * @param name Product name
     * @param description Product description
     * @param price Product price
     * @param quantity Product quantity
     * @param damage Weapon damage
     * @param weaponType Weapon type
     * @param bladeLength Sword blade length
     */
    public Sword(String name, String description,
                 double price, int quantity,
                 int damage,
                 String weaponType,
                 double bladeLength)
    {
        super(name, description, price, quantity,
              damage, weaponType);

        this.bladeLength = bladeLength;
    }

    /**
     * Returns the blade length.
     *
     * @return Blade length
     */
    public double getBladeLength()
    {
        return bladeLength;
    }

    /**
     * Sets the blade length.
     *
     * @param bladeLength Sword blade length
     */
    public void setBladeLength(double bladeLength)
    {
        this.bladeLength = bladeLength;
    }

    /**
     * Returns a string representation of the sword.
     *
     * @return Sword information
     */
    @Override
    public String toString()
    {
        return super.toString() +
               " Blade Length: " + bladeLength;
    }
}