package storefront;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Handles communication between the Store Front
 * and the Administration Application.
 *
 * @author Nejla Yber
 */
public class AdminService
{
    // Network objects
    private ServerSocket serverSocket;
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    // Store inventory
    private InventoryManager inventory;

    /**
     * Creates the admin service.
     *
     * @param inventory Store inventory
     */
    public AdminService(InventoryManager inventory)
    {
        this.inventory = inventory;
    }

    /**
     * Starts the administration server.
     */
    public void startServer()
    {
        try
        {
            // Create the server socket
            serverSocket = new ServerSocket(9999);

            System.out.println("Administration Service started...");
            System.out.println("Waiting for admin connection...");

            // Wait for an admin application
            socket = serverSocket.accept();

            System.out.println("Admin connected.");

            // Create input and output streams
            in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            out = new PrintWriter(
                    socket.getOutputStream(), true);

            // Process commands
            processCommands();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    /**
     * Processes commands received from the
     * Administration Application.
     */
    private void processCommands()
    {
        try
        {
        	while (true)
        	{
        	    System.out.println("Waiting for command...");

        	    String request = in.readLine();

        	    System.out.println("Command received: " + request);

        	    if (request == null)
        	    {
        	        break;  	
        	    }

             // Return inventory
        	    if (request.equals("R"))
        	    {
        	        System.out.println("Received R command.");

        	        String json = inventory.getInventoryAsJson();

        	        System.out.println("===== JSON SENT TO CLIENT =====");
        	        System.out.println(json);

        	        out.println(json);
        	        out.flush();

        	        System.out.println("JSON sent successfully.");
        	    }

             // Update inventory
                else if (request.equals("U"))
                {
                    try
                    {
                        // Read the JSON inventory from the client
                        String json = in.readLine();

                        // Convert JSON into product objects
                        com.fasterxml.jackson.databind.ObjectMapper mapper =
                                new com.fasterxml.jackson.databind.ObjectMapper();

                        SalableProduct[] products =
                                mapper.readValue(json, SalableProduct[].class);

                        // Store the products in an ArrayList
                        java.util.ArrayList<SalableProduct> updatedInventory =
                                new java.util.ArrayList<>();

                        for (SalableProduct product : products)
                        {
                            updatedInventory.add(product);
                        }

                        // Update the inventory
                        inventory.updateInventory(updatedInventory);

                        // Save the updated inventory
                        FileService fileService = new FileService();
                        fileService.saveInventory("inventory.json",
                                inventory.getProducts());

                        // Send success message
                        out.println("Inventory updated successfully.");
                    }
                    catch (Exception e)
                    {
                        e.printStackTrace();
                        out.println("Inventory update failed.");
                    }
                }  

                // Unknown command
                else
                {
                    out.println("Invalid Command");
                }
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
    /**
     * Closes all network resources.
     */
    public void stopServer()
    {
        try
        {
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

            if (serverSocket != null)
            {
                serverSocket.close();
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}