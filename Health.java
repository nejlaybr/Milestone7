package storefront;

import com.fasterxml.jackson.annotation.JsonTypeName;

/**
 * Represents a health item in the store.
 * Extends the SalableProduct class.
 *
 * @author Nejla Yber
 */
@JsonTypeName("health")
public class Health extends SalableProduct
{
    private int healingPoints;
    private int duration;

    /**
     * Default constructor for Jackson.
     */
    public Health()
    {
        super();
    }

    /**
     * Creates a health item product.
     *
     * @param name Product name
     * @param description Product description
     * @param price Product price
     * @param quantity Product quantity
     * @param healingPoints Health restoration value
     * @param duration Duration of effect
     */
    public Health(String name, String description,
                  double price, int quantity,
                  int healingPoints, int duration)
    {
        super(name, description, price, quantity);
        this.healingPoints = healingPoints;
        this.duration = duration;
    }

    /**
     * Returns the healing points value.
     *
     * @return Healing points
     */
    public int getHealingPoints()
    {
        return healingPoints;
    }

    /**
     * Sets the healing points value.
     *
     * @param healingPoints Healing points
     */
    public void setHealingPoints(int healingPoints)
    {
        this.healingPoints = healingPoints;
    }

    /**
     * Returns the duration of the effect.
     *
     * @return Duration
     */
    public int getDuration()
    {
        return duration;
    }

    /**
     * Sets the duration of the effect.
     *
     * @param duration Duration
     */
    public void setDuration(int duration)
    {
        this.duration = duration;
    }

    /**
     * Returns a string representation of the health item.
     *
     * @return Health item information
     */
    @Override
    public String toString()
    {
        return super.toString() +
               " Healing Points: " + healingPoints +
               " Duration: " + duration;
    }
}