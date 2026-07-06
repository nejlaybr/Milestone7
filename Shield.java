package storefront;

import com.fasterxml.jackson.annotation.JsonTypeName;

/**
 * Represents a shield armor.
 * Extends the Armor class.
 *
 * @author Nejla Yber
 */

@JsonTypeName("shield")
public class Shield extends Armor
{
    private double blockRate;

    /**
     * Default constructor for Jackson.
     */
    public Shield()
    {
        super();
    }
    /**
     * Creates a shield.
     *
     * @param name Product name
     * @param description Product description
     * @param price Product price
     * @param quantity Product quantity
     * @param defense Defense value
     * @param armorMaterial Armor material
     * @param blockRate Shield block rate
     */
    public Shield(String name, String description,
                  double price, int quantity,
                  int defense,
                  String armorMaterial,
                  double blockRate)
    {
        super(name, description, price, quantity,
              defense, armorMaterial);

        this.blockRate = blockRate;
    }

    /**
     * Returns the shield block rate.
     *
     * @return Block rate
     */
    public double getBlockRate()
    {
        return blockRate;
    }

    /**
     * Sets the shield block rate.
     *
     * @param blockRate Shield block rate
     */
    public void setBlockRate(double blockRate)
    {
        this.blockRate = blockRate;
    }

    @Override
    public String toString()
    {
        return super.toString() +
               " Block Rate: " + blockRate;
    }
}