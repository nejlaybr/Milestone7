package storefront;

/**
 * Represents an armor product in the store.
 * Extends the SalableProduct class.
 *
 * @author Nejla Yber
 */
public class Armor extends SalableProduct
{
    private int defense;
    private String armorMaterial;

    /**
     * Default constructor for Jackson.
     */
    public Armor()
    {
        super();
    }

    /**
     * Creates an armor product.
     *
     * @param name Product name
     * @param description Product description
     * @param price Product price
     * @param quantity Product quantity
     * @param defense Armor defense value
     * @param armorMaterial Armor material
     */
    public Armor(String name, String description,
                 double price, int quantity,
                 int defense, String armorMaterial)
    {
        super(name, description, price, quantity);
        this.defense = defense;
        this.armorMaterial = armorMaterial;
    }

    /**
     * Returns the armor defense value.
     *
     * @return Armor defense value
     */
    public int getDefense()
    {
        return defense;
    }

    /**
     * Sets the armor defense value.
     *
     * @param defense Armor defense value
     */
    public void setDefense(int defense)
    {
        this.defense = defense;
    }

    /**
     * Returns the armor material.
     *
     * @return Armor material
     */
    public String getArmorMaterial()
    {
        return armorMaterial;
    }

    /**
     * Sets the armor material.
     *
     * @param armorMaterial Armor material
     */
    public void setArmorMaterial(String armorMaterial)
    {
        this.armorMaterial = armorMaterial;
    }

    /**
     * Returns a string representation of the armor.
     *
     * @return Armor information
     */
    @Override
    public String toString()
    {
        return super.toString() +
               " Defense: " + defense +
               " Armor Material: " + armorMaterial;
    }
}