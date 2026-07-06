package storefront;

import java.util.Scanner;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Administration Application for the Fantasy Game Store.
 * Allows the administrator to communicate with
 * the Store Front application.
 *
 * @author Nejla Yber
 */
public class AdminApplication
{
    /**
     * Starts the Administration Application.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        
     // Network objects
        Socket socket = null;
        BufferedReader in = null;
        PrintWriter out = null;
     // Connect to the Store Front server
        try
        {
            socket = new Socket("localhost", 9999);

            // Create input and output streams
            in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            out = new PrintWriter(
                    socket.getOutputStream(), true);
        }
        catch (IOException e)
        {
            System.out.println("Unable to connect to Store Front.");
            return;
        }

        int choice = 0;

        while (choice != 3)
        {
            System.out.println();
            System.out.println("===== ADMIN MENU =====");
            System.out.println("1. View Inventory");
            System.out.println("2. Update Inventory");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice)
            {
            case 1:
                try
                {
                    // Send the Read Inventory command
                    System.out.println("Sending R command...");
                    out.println("R");

                    // Wait for the server response
                    System.out.println("Waiting for server response...");
                    String response = in.readLine();

                    System.out.println("===== RESPONSE FROM SERVER =====");
                    System.out.println(response);
                    
                    // Display the response received
                    System.out.println("Response received:");
                    System.out.println(response);

                    ObjectMapper mapper = new ObjectMapper();
                    mapper.findAndRegisterModules();

                    SalableProduct[] products =
                            mapper.readValue(response, SalableProduct[].class);

                    // Display the inventory
                    System.out.println();
                    System.out.println("===== STORE INVENTORY =====");

                    for (SalableProduct product : products)
                    {
                        product.displayProduct();
                    }
                }
                catch (Exception e)
                {
                    e.printStackTrace();
                }
                break;
            case 2:
                try
                {
                    // Load the inventory from the JSON file
                    FileService fileService = new FileService();
                    ArrayList<SalableProduct> products =
                            fileService.loadInventory("inventory.json");
                    for (SalableProduct p : products)
                    {
                        System.out.println(p.getClass().getName());
                    }
                    
                    // Convert the inventory to JSON
                    ObjectMapper mapper = new ObjectMapper();
                    mapper.findAndRegisterModules();

                    String json = mapper.writeValueAsString(products);

                    System.out.println("Sending Update JSON:");
                    System.out.println(json);

                    // Send the Update command
                    out.println("U");

                    // Send the JSON inventory
                    out.println(json);

                    // Display the server response
                    String response = in.readLine();
                    System.out.println(response);
                }
                catch (Exception e)
                {
                    System.out.println("Unable to update inventory.");
                }
                break;

            case 3:
                try
                {
                    // Close the network resources
                    if (in != null)
                    {
                        in.close();
                    }

                    if (out != null)
                    {
                        out.close();
                    }

                    if (socket != null)
                    {
                        socket.close();
                    }
                }
                catch (IOException e)
                {
                    System.out.println("Error closing connection.");
                }

                System.out.println("Goodbye!");
                break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}