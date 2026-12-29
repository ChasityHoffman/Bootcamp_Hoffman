# Video Game Store API

A Spring Boot REST API for an online video game store. Customers can register, browse products by category, manage a shopping cart, save a profile address, and place orders. Orders reduce product stock and clear the cart in one transaction.

## Tech Stack

- Java 17+ and Spring Boot
- Spring Security with token-based login
- MySQL with JPA/Hibernate
- Springdoc OpenAPI (Swagger UI)
- IntelliJ IDEA

## Features

- **Authentication:** register and log in. Protected endpoints require a Bearer token.
- **Categories and products:** browse categories, list products, and search by name.
- **Shopping cart:** add products, change quantities, remove items, and clear the cart.
- **Profile:** save a shipping address that checkout uses.
- **Checkout:** validates stock, saves the order and line items, reduces product stock, and clears the cart.

## Database Setup

1. Create the database in MySQL:
   ```sql
   CREATE DATABASE videogamestore;
   ```
2. Update `src/main/resources/application.properties` with your MySQL username and password.
3. Start the application. Tables are created from the JPA models.

## Running the Project

1. Open the project in IntelliJ and run `ECommerceApplication`.
2. The API runs at `http://localhost:8080`.
3. API documentation is at `http://localhost:8080/swagger-ui/index.html`.

## Key Endpoints

| Method | Endpoint | Description | Auth |
|---|---|---|---|
| POST | `/register` | Create an account | No |
| POST | `/login` | Log in and receive a token | No |
| GET | `/products` | List products | No |
| GET | `/categories` | List categories | No |
| GET | `/cart` | View your cart | Yes |
| POST | `/cart/products/{productId}` | Add a product to the cart | Yes |
| PUT | `/cart/products/{productId}` | Update quantity (0 removes the item) | Yes |
| DELETE | `/cart` | Clear the cart | Yes |
| GET | `/profile` | View your profile | Yes |
| PUT | `/profile` | Update your profile | Yes |
| POST | `/orders` | Check out and place an order | Yes |

## Code Highlight: Checkout

`OrderService.checkout` runs in a single transaction. If any step fails, the database rolls back, so stock is never reduced for a failed order.

```java
// Replace this block with your actual OrderService.checkout method.
@Transactional
public Order checkout(int userId) {
    // 1. Load the user's cart and profile
    // 2. Verify every product has enough stock
    // 3. Create the Order and OrderLineItems from the cart
    // 4. Reduce each product's stock
    // 5. Save the order and clear the shopping cart
    // 6. Return the saved order
}
```

## Testing

Tested with Insomnia and MySQL Workbench:

1. Register and log in to get a token.
2. Add products to the cart and update quantities.
3. Save a profile address.
4. Call `POST /orders`, then confirm the new row in `orders` and `order_line_items`, the reduced stock in `products`, and the empty `shopping_cart`.

## Screenshots

- Swagger UI: `docs/swagger.png`
- Cart after adding items: `docs/cart.png`
- Order confirmation: `docs/checkout.png`

## Known Issues

- The course client's cart page does not show a Checkout button. Checkout works through the API (`POST /orders`).
- Some product images do not load. Image paths in the product data need correcting.

## Future Features (Ranked)

1. Order history page
2. Product reviews
3. Admin dashboard
4. Coupon codes
5. Password reset
6. Hashed passwords (currently stored in plain text, so this should be the first security fix)

## Author

Chasity Hoffman, Bootcamp Capstone 3
