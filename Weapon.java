package storefront;

/**
 * Represents a weapon product in the store.
 * Extends the SalableProduct class.
 *
 * @author Nejla Yber
 */
public class Weapon extends SalableProduct
{
    private int damage;
    private String weaponType;

    /**
     * Default constructor for Jackson.
     */
    public Weapon()
    {
        super();
    }

    /**
     * Creates a weapon product.
     *
     * @param name Product name
     * @param description Product description
     * @param price Product price
     * @param quantity Product quantity
     * @param damage Weapon damage
     * @param weaponType Weapon type
     */
    public Weapon(String name, String description,
                  double price, int quantity,
                  int damage, String weaponType)
    {
        super(name, description, price, quantity);
        this.damage = damage;
        this.weaponType = weaponType;
    }

    /**
     * Returns the weapon damage.
     *
     * @return Weapon damage
     */
    public int getDamage()
    {
        return damage;
    }
    
    /**
     * Sets the weapon damage.
     *
     * @param damage Weapon damage
     */
    public void setDamage(int damage)
    {
        this.damage = damage;
    }
    
    /**
     * Returns the weapon type.
     *
     * @return Weapon type
     */
    public String getWeaponType()
    {
        return weaponType;
    }
    
    /**
     * Sets the weapon type.
     *
     * @param weaponType Weapon type
     */
    public void setWeaponType(String weaponType)
    {
        this.weaponType = weaponType;
    }
    
    /**
     * Returns a string representation of the weapon.
     *
     * @return Weapon information
     */
    @Override
    public String toString()
    {
        return super.toString() +
               " Damage: " + damage +
               " Weapon Type: " + weaponType;
    }
}