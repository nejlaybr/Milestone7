package storefront;

import java.util.Scanner;

/**
 * Main Store Front application for the Fantasy Game Store.
 * Allows users to view products, purchase products,
 * view the shopping cart, return products, and exit.
 *
 * @author Nejla Yber
 */
public class StoreFront
{
    /**
     * Starts the Fantasy Game Store application.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args)
    {
        // Create the file service
        FileService fileService = new FileService();

        // Create the inventory manager
        InventoryManager inventory = new InventoryManager();

        // Load inventory from the JSON file
        try
        {
            inventory.updateInventory(
                    fileService.loadInventory("inventory.json"));
        }
        catch (InventoryException e)
        {
            System.out.println(e.getMessage());
        }

        // Create the shopping cart
        ShoppingCart cart = new ShoppingCart();

        // Create the administration service
        AdminService adminService = new AdminService(inventory);

        // Start the administration server in a background thread
        ServerThread serverThread = new ServerThread(adminService);
        serverThread.start();

        // Create the keyboard scanner
        Scanner scanner = new Scanner(System.in);

        // Display welcome message
        System.out.println("=================================");
        System.out.println(" Welcome to the Fantasy Game Store");
        System.out.println("=================================");

        int choice = 0;

        // Continue until the user chooses Exit
        while (choice != 7)
        {
            // Display menu options
            System.out.println();
            System.out.println("1. View Products");
            System.out.println("2. Buy Product");
            System.out.println("3. View Cart");
            System.out.println("4. Return Product");
            System.out.println("5. Sort Products A-Z");
            System.out.println("6. Sort Products Z-A");
            System.out.println("7. Exit");

            // Read the user's menu selection
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice)
            {
                // Display all available products
                case 1:
                    inventory.showProducts();
                    break;

                // Purchase a product
                case 2:
                    inventory.showProducts();

                    System.out.print("Choose product number: ");
                    int productNumber = scanner.nextInt();

                    // Verify the product number is valid
                    if (productNumber > 0 &&
                        productNumber <= inventory.getSize())
                    {
                        SalableProduct product =
                                inventory.getProduct(productNumber - 1);

                        cart.addProduct(product);
                        inventory.removeProduct(product);

                        System.out.println(product.getName()
                                + " added to cart.");
                    }
                    else
                    {
                        System.out.println("Invalid product.");
                    }

                    break;

                // Display shopping cart contents
                case 3:
                    cart.showCart();
                    break;

                // Return the first product from the cart
                case 4:
                    if (cart.getProducts().size() > 0)
                    {
                        SalableProduct product =
                                cart.getProducts().get(0);

                        cart.removeProduct(product);
                        inventory.addProduct(product);

                        System.out.println(product.getName()
                                + " returned to inventory.");
                    }
                    else
                    {
                        System.out.println("Shopping cart is empty.");
                    }

                    break;

                // Sort products in ascending order
                case 5:
                    inventory.sortAscending();
                    inventory.showProducts();
                    break;

                // Sort products in descending order
                case 6:
                    inventory.sortDescending();
                    inventory.showProducts();
                    break;

                // Exit the application
                case 7:
                    System.out.println("Thank you for visiting!");
                    break;

                // Handle invalid menu selections
                default:
                    System.out.println("Invalid option.");
            }
        }

        // Close the scanner before exiting
        scanner.close();
    }
}