package day3;

//Custom Exception
class InvalidPriceException extends Exception {

 public InvalidPriceException(String message) {
     super(message);
 }
}

//Abstract Parent Class
abstract class Product {

 // Encapsulation
 private String productId;
 private String productName;
 private double price;

 // Constructor
 public Product(String productId, String productName, double price)
         throws InvalidPriceException {

     if (price <= 0) {
         throw new InvalidPriceException(
                 "Product price must be greater than zero."
         );
     }

     this.productId = productId;
     this.productName = productName;
     this.price = price;
 }

 // Getters
 public String getProductId() {
     return productId;
 }

 public String getProductName() {
     return productName;
 }

 public double getPrice() {
     return price;
 }

 // Abstract method
 public abstract double calculateDiscount();

 // Final price
 public double calculateFinalPrice() {
     return price - calculateDiscount();
 }
}

//Electronics
class Electronics extends Product {

 public Electronics(String productId, String productName, double price)
         throws InvalidPriceException {

     super(productId, productName, price);
 }

 @Override
 public double calculateDiscount() {
     return getPrice() * 0.10;
 }
}

//Clothing
class Clothing extends Product {

 public Clothing(String productId, String productName, double price)
         throws InvalidPriceException {

     super(productId, productName, price);
 }

 @Override
 public double calculateDiscount() {
     return getPrice() * 0.20;
 }
}

//Grocery
class Grocery extends Product {

 public Grocery(String productId, String productName, double price)
         throws InvalidPriceException {

     super(productId, productName, price);
 }

 @Override
 public double calculateDiscount() {
     return getPrice() * 0.05;
 }
}

//Main Class
public class OnlineShoppingSystem {

 public static void main(String[] args) {

     try {

         // Parent references -> Child objects
         Product product1 =
                 new Electronics(
                         "E101",
                         "Laptop",
                         50000
                 );

         Product product2 =
                 new Clothing(
                         "C201",
                         "T-Shirt",
                         1500
                 );

         Product product3 =
                 new Grocery(
                         "G301",
                         "Rice Bag",
                         2000
                 );

         displayProduct(product1);
         displayProduct(product2);
         displayProduct(product3);

         // Invalid product
         try {

             Product invalidProduct =
                     new Electronics(
                             "E999",
                             "Invalid Laptop",
                             -5000
                     );

         } catch (InvalidPriceException e) {

             System.out.println("\nInvalid Product Error: "
                     + e.getMessage());
         }

     } catch (InvalidPriceException e) {

         System.out.println("Product Error: " + e.getMessage());

     } finally {

         System.out.println("\nProduct processing completed.");
     }
 }

 // Display method
 public static void displayProduct(Product product) {

     System.out.println("\n-----------------------------");

     System.out.println("Product ID: "
             + product.getProductId());

     System.out.println("Product Name: "
             + product.getProductName());

     System.out.println("Original Price: Rs."
             + product.getPrice());

     System.out.println("Discount Amount: Rs."
             + product.calculateDiscount());

     System.out.println("Final Price: Rs."
             + product.calculateFinalPrice());

     System.out.println("-----------------------------");
 }
}
