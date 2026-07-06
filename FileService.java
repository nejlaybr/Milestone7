package storefront;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Handles loading and saving the store inventory
 * using JSON files.
 *
 * @author Nejla Yber
 */
public class FileService
{
    /**
     * Loads the inventory from a JSON file.
     *
     * @param fileName Name of the JSON file
     * @return List of products loaded from the file
     * @throws InventoryException if the file cannot be read
     */
    public ArrayList<SalableProduct> loadInventory(String fileName)
            throws InventoryException
    {
        try
        {
            ObjectMapper mapper = new ObjectMapper();

            File file = new File(fileName);

            SalableProduct[] products =
                    mapper.readValue(file, SalableProduct[].class);

            ArrayList<SalableProduct> inventory =
                    new ArrayList<>();

            for (SalableProduct product : products)
            {
                inventory.add(product);
            }

            return inventory;
        }
        catch (IOException e)
        {
            throw new InventoryException(
                    "Unable to load inventory file.");
        }
    }

    /**
     * Saves the inventory to a JSON file.
     *
     * @param fileName Name of the JSON file
     * @param products Products to save
     * @throws InventoryException if the file cannot be written
     */
    public void saveInventory(String fileName,
            ArrayList<SalableProduct> products)
            throws InventoryException
    {
        try
        {
            ObjectMapper mapper = new ObjectMapper();

            mapper.writerWithDefaultPrettyPrinter()
                  .writeValue(new File(fileName), products);
        }
        catch (IOException e)
        {
            throw new InventoryException(
                    "Unable to save inventory file.");
        }
    }
}