package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.models.User;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/cart")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ShoppingCartController
{
    private final ShoppingCartService shoppingCartService;
    private final UserService userService;

    public ShoppingCartController(ShoppingCartService shoppingCartService, UserService userService)
    {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }

    // helper: get the logged-in user's id from the token
    private int getUserId(Principal principal)
    {
        User user = userService.getByUserName(principal.getName());

        if (user == null)
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);

        return user.getId();
    }

    // GET http://localhost:8080/cart
    @GetMapping("")
    public ShoppingCart getCart(Principal principal)
    {
        return shoppingCartService.getByUserId(getUserId(principal));
    }

    // POST http://localhost:8080/cart/products/15
    @PostMapping("products/{productId}")
    public ResponseEntity<ShoppingCart> addProduct(@PathVariable int productId, Principal principal)
    {
        int userId = getUserId(principal);

        shoppingCartService.addProduct(userId, productId);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(shoppingCartService.getByUserId(userId));
    }

    // PUT http://localhost:8080/cart/products/15   body: { "quantity": 3 }
    @PutMapping("products/{productId}")
    public ShoppingCart updateProduct(@PathVariable int productId,
                                      @RequestBody ShoppingCartItem item,
                                      Principal principal)
    {
        int userId = getUserId(principal);

        shoppingCartService.updateProduct(userId, productId, item);

        return shoppingCartService.getByUserId(userId);
    }

    // DELETE http://localhost:8080/cart
    @DeleteMapping("")
    public ShoppingCart clearCart(Principal principal)
    {
        int userId = getUserId(principal);

        shoppingCartService.clearCart(userId);

        return shoppingCartService.getByUserId(userId);
    }
}

