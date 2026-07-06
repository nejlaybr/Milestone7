package storefront;

import com.fasterxml.jackson.annotation.JsonTypeName;

/**
 * Represents a helmet armor.
 * Extends the Armor class.
 *
 * @author Nejla Yber
 */
@JsonTypeName("helmet")
public class Helmet extends Armor
{
    private String material;

    /**
     * Default constructor for Jackson.
     */
    public Helmet()
    {
        super();
    }


    /**
     * Creates a helmet.
     *
     * @param name Product name
     * @param description Product description
     * @param price Product price
     * @param quantity Product quantity
     * @param defense Defense value
     * @param armorMaterial Armor material
     * @param material Helmet material
     */
    public Helmet(String name, String description,
                  double price, int quantity,
                  int defense,
                  String armorMaterial,
                  String material)
    {
        super(name, description, price, quantity,
              defense, armorMaterial);

        this.material = material;
    }

    /**
     * Returns the helmet material.
     *
     * @return Helmet material
     */
    public String getMaterial()
    {
        return material;
    }

    /**
     * Sets the helmet material.
     *
     * @param material Helmet material
     */
    public void setMaterial(String material)
    {
        this.material = material;
    }

    /**
     * Returns a string representation of the helmet.
     *
     * @return Helmet information
     */
    @Override
    public String toString()
    {
        return super.toString() +
               " Material: " + material;
    }
}