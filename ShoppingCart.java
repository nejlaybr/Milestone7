package storefront;

import java.util.ArrayList;

/**
 * Stores products selected by the user.
 * Allows products to be added and displayed.
 *
 * @author Nejla Yber
 */
public class ShoppingCart
{
    private ArrayList<SalableProduct> cart;

    /**
     * Creates an empty shopping cart.
     */
    public ShoppingCart()
    {
        cart = new ArrayList<>();
    }

    /**
     * Adds a product to the shopping cart.
     *
     * @param product Product to add
     */
    public void addProduct(SalableProduct product)
    {
        cart.add(product);
        System.out.println(product.getName() + " added to cart.");
    }

    /**
     * Displays all products in the shopping cart.
     */
    public void showCart()
    {
        System.out.println("Shopping Cart:");

        for (SalableProduct product : cart)
        {
            product.displayProduct();
        }
    }

    /**
     * Removes a product from the shopping cart.
     *
     * @param product Product to remove
     */
    public void removeProduct(SalableProduct product)
    {
        cart.remove(product);
    }

    /**
     * Returns all products in the shopping cart.
     *
     * @return List of products in the cart
     */
    public ArrayList<SalableProduct> getProducts()
    {
        return cart;
    }

    /**
     * Removes all products from the shopping cart.
     */
    public void emptyCart()
    {
        cart.clear();
    }
}