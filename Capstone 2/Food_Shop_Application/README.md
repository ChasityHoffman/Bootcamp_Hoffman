# Senshi's Cauldron

A point-of-sale (POS) application for a fantasy monster-food shop, built in Java
with JavaFX. Customers build custom soups, add drinks and sides, and receive a
timestamped receipt file when they check out.


## Features

- **Home Screen** with New Order and Exit. The app keeps running until you exit.
- **Order Screen** listing everything added so far, with a running total.
- **Add Soup Screen**: choose a soup type and one of three sizes, then pick
  toppings by category (Protein, Vegetable, Seasoning). Any topping can be
  marked as an extra portion, and each soup can take a special preparation.
- **Signature Soups**: Hippogriff Soup arrives pre-loaded with its signature
  toppings and can still be customized.
- **Add Drink Screen**: choose flavor and size.
- **Add Side Screen**: choose side and size.
- **Checkout Screen**: shows every item with all of its toppings and the total
  cost, then saves a receipt to `src/main/resources/receipts`.
- **Order validation**: an order with no soup must include a drink or a side.

## OOP concepts used

- **Inheritance**: `Drink`, `Side` and `DungeonSoup` extend `Product`.
  `SignatureSoup` extends `DungeonSoup`.
- **Interfaces**: `Product` implements `Pricable`, so every orderable item must
  price itself.
- **Polymorphism**: `Order` holds an `ArrayList<Product>`. Totals are computed by
  calling `calculatePrice()` on each item without knowing its exact class.
- **Collections**: `ArrayList` stores the order's products and each soup's toppings.
- **File I/O**: ingredients are read from `ingredients.csv`; receipts are written
  to the `receipts` folder.
- **Enums**: `Size`, `SoupType`, `DrinkFlavor`, `SideType` and `IngredientType`
  keep every menu option strongly typed.

## Project structure
src/main/java/org/example/ enums/ Size, SoupType, DrinkFlavor, SideType, IngredientType interfaces/ Pricable model/ Product, DungeonSoup, SignatureSoup, Drink, Side, Ingredient, Order services/ IngredientFileManager, ReceiptWriter ui/ Launcher, App, Navigator, HomeScreen, OrderScreen, AddSoupScreen, AddDrinkScreen, AddSideScreen, CheckoutScreen src/main/resources/ styles/senshi.css Theme for every screen ingredients.csv Menu data: name, type, premium receipts/ Written on checkout


## How to run

Requirements: Java 17 or newer and Maven. JavaFX 21 downloads automatically.

**From IntelliJ IDEA (recommended)**

1. Open the project and let Maven finish loading.
2. Open `src/main/java/org/example/ui/Launcher.java`.
3. Right-click the file and choose **Run 'Launcher.main()'**.

Always run `Launcher`, not `App`. Running `App` directly can fail with
"JavaFX runtime components are missing".

**From a terminal**
mvn javafx:run


## How to use

1. On the Home Screen, choose **NEW ORDER**.
2. On the Order Screen, use the numbered buttons to add soups, drinks and sides.
3. Each item opens its own customization screen. Choose **ADD TO ORDER** to
   return to the order screen with the new item listed.
4. Choose **4) CHECKOUT** to review the order and its total.
5. Choose **CONFIRM ORDER** to save the receipt and return home.

The receipt is written under `src/main/resources/receipts` using the date and time of the order,
for example `20261202-181300.txt`.

## Class diagram

The UML class diagram is in `docs/class-diagram.png`.

## Author

Chasity  Hoffman
