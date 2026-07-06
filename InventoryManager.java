package storefront;

import java.util.ArrayList;
import java.util.Collections;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Manages the inventory of products available in the store.
 * Stores and displays products for purchase.
 *
 * @author Nejla Yber
 */
public class InventoryManager
{
    // List of products in the inventory
    private ArrayList<SalableProduct> products;

    /**
     * Creates the inventory and loads default products.
     */
    public InventoryManager()
    {
        products = new ArrayList<>();

        products.add(new Sword("Steel Sword",
                "Sharp steel sword",
                50.0, 5,
                25,
                "Melee",
                36.5));

        products.add(new Gun("Hunter Rifle",
                "Long range firearm",
                80.0, 4,
                40,
                "Ranged",
                30));

        products.add(new Shield("Wooden Shield",
                "Strong defensive shield",
                40.0, 3,
                15,
                "Wood",
                0.80));

        products.add(new Helmet("Iron Helmet",
                "Protective iron helmet",
                35.0, 3,
                10,
                "Iron",
                "Iron"));
        
        products.add(new Health("Health Potion",
                "Restores health",
                10.0, 10,
                50, 5));
      
    }

    /**
     * Displays all products in the inventory.
     */
    public void showProducts()
    {
        for (int i = 0; i < products.size(); i++)
        {
            System.out.println((i + 1) + ". ");
            products.get(i).displayProduct();
        }
    }

    /**
     * Returns a product from the inventory.
     *
     * @param index Product index
     * @return Product at the specified index
     */
    public SalableProduct getProduct(int index)
    {
        return products.get(index);
    }

    /**
     * Returns the number of products in the inventory.
     *
     * @return Inventory size
     */
    public int getSize()
    {
        return products.size();
    }

    /**
     * Adds a product to the inventory.
     *
     * @param product Product to add
     */
    public void addProduct(SalableProduct product)
    {
        products.add(product);
    }

    /**
     * Removes a product from the inventory.
     *
     * @param product Product to remove
     */
    public void removeProduct(SalableProduct product)
    {
        products.remove(product);
    }

    /**
     * Returns all products in the inventory.
     *
     * @return List of products
     */
    public ArrayList<SalableProduct> getProducts()
    {
        return products;
    }

    /**
     * Sorts products by name and price in ascending order.
     */
    public void sortAscending()
    {
        Collections.sort(products);
    }

    /**
     * Sorts products by name and price in descending order.
     */
    public void sortDescending()
    {
        Collections.sort(products, Collections.reverseOrder());
    }

    /**
     * Returns the inventory in JSON format.
     *
     * @return Inventory as a JSON string
     */
    public String getInventoryAsJson()
    {
        ObjectMapper mapper = new ObjectMapper();

        try
        {
        	for (SalableProduct product : products)
        	{
        	    System.out.println("Class = " + product.getClass().getName());
        	}

        	String json = mapper.writerFor(
        	        mapper.getTypeFactory().constructCollectionType(
        	                ArrayList.class, SalableProduct.class))
        	        .writeValueAsString(products);

            System.out.println("===== SERVER JSON =====");
            System.out.println(json);

            return json;
        }
        catch (JsonProcessingException e)
        {
            e.printStackTrace();
            return "";
        }
    }
    /**
     * Updates the inventory with a new list of products.
     *
     * @param newProducts Updated inventory
     */
    public void updateInventory(ArrayList<SalableProduct> newProducts)
    {
        products.clear();
        products.addAll(newProducts);
    }
}