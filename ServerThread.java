package storefront;

/**
 * Runs the admin server in a separate thread.
 * This allows the Store Front to continue running
 * while listening for admin requests.
 *
 * @author Nejla Yber
 */
public class ServerThread extends Thread
{
    // Admin service object
    private AdminService adminService;

    /**
     * Constructor
     *
     * @param adminService Admin service object
     */
    public ServerThread(AdminService adminService)
    {
        this.adminService = adminService;
    }

    /**
     * Starts the server thread
     */
    @Override
    public void run()
    {
        adminService.startServer();
    }
}