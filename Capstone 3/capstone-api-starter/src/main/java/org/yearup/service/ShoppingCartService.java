package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.util.List;

@Service
public class ShoppingCartService
{
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    // GET: load the user's cart rows, look up each product, and build the ShoppingCart
    public ShoppingCart getByUserId(int userId)
    {
        ShoppingCart cart = new ShoppingCart();

        List<CartItem> rows = shoppingCartRepository.findByUserId(userId);

        for (CartItem row : rows)
        {
            Product product = productService.getById(row.getProductId());

            if (product == null)
                continue; // skip rows pointing to deleted products

            ShoppingCartItem item = new ShoppingCartItem();
            item.setProduct(product);
            item.setQuantity(row.getQuantity());

            cart.add(item);
        }

        return cart;
    }

    // POST: add one of the product, or increase quantity if it's already in the cart
    @Transactional
    public void addProduct(int userId, int productId)
    {
        if (productService.getById(productId) == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found.");

        CartItem row = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (row == null)
        {
            row = new CartItem();
            row.setUserId(userId);
            row.setProductId(productId);
            row.setQuantity(1);
        }
        else
        {
            row.setQuantity(row.getQuantity() + 1);
        }

        shoppingCartRepository.save(row);
    }

    // PUT: set the quantity for a product already in the cart
    @Transactional
    public void updateProduct(int userId, int productId, ShoppingCartItem item)
    {
        CartItem row = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (row == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product is not in your cart.");

        // quantity of 0 or less removes the item from the cart
        if (item.getQuantity() < 1)
        {
            shoppingCartRepository.delete(row);
            return;
        }

        row.setQuantity(item.getQuantity());
        shoppingCartRepository.save(row);
    }

    // DELETE: remove every row for this user
    @Transactional
    public void clearCart(int userId)
    {
        shoppingCartRepository.deleteByUserId(userId);
    }
}
