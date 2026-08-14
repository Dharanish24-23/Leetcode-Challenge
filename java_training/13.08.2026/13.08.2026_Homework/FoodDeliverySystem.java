package day3;

//Custom Exception
class InvalidOrderException extends Exception {

 public InvalidOrderException(String message) {
     super(message);
 }
}

//Abstract Parent Class
abstract class FoodOrder {

 // Encapsulation
 private String orderId;
 private String customerName;
 private String foodName;
 private double price;
 private int quantity;

 // Constructor
 public FoodOrder(String orderId, String customerName,
                  String foodName, double price, int quantity)
         throws InvalidOrderException {

     if (price <= 0) {
         throw new InvalidOrderException(
                 "Food price must be greater than zero."
         );
     }

     if (quantity <= 0) {
         throw new InvalidOrderException(
                 "Quantity must be greater than zero."
         );
     }

     this.orderId = orderId;
     this.customerName = customerName;
     this.foodName = foodName;
     this.price = price;
     this.quantity = quantity;
 }

 // Getters
 public String getOrderId() {
     return orderId;
 }

 public String getCustomerName() {
     return customerName;
 }

 public String getFoodName() {
     return foodName;
 }

 public double getPrice() {
     return price;
 }

 public int getQuantity() {
     return quantity;
 }

 // Food cost
 public double calculateFoodCost() {
     return price * quantity;
 }

 // Abstract method
 public abstract double calculateDeliveryCharge();

 public abstract double calculateFinalBill();
}

//Restaurant Order
class RestaurantOrder extends FoodOrder {

 public RestaurantOrder(String orderId, String customerName,
                        String foodName, double price, int quantity)
         throws InvalidOrderException {

     super(orderId, customerName, foodName, price, quantity);
 }

 @Override
 public double calculateDeliveryCharge() {
     return 50;
 }

 @Override
 public double calculateFinalBill() {
     return calculateFoodCost()
             + calculateDeliveryCharge();
 }
}

//Fast Food Order
class FastFoodOrder extends FoodOrder {

 public FastFoodOrder(String orderId, String customerName,
                      String foodName, double price, int quantity)
         throws InvalidOrderException {

     super(orderId, customerName, foodName, price, quantity);
 }

 @Override
 public double calculateDeliveryCharge() {
     return 30;
 }

 @Override
 public double calculateFinalBill() {
     return calculateFoodCost()
             + calculateDeliveryCharge();
 }
}

//Premium Order
class PremiumOrder extends FoodOrder {

 public PremiumOrder(String orderId, String customerName,
                     String foodName, double price, int quantity)
         throws InvalidOrderException {

     super(orderId, customerName, foodName, price, quantity);
 }

 @Override
 public double calculateDeliveryCharge() {
     return 0;
 }

 @Override
 public double calculateFinalBill() {
     return calculateFoodCost()
             + calculateDeliveryCharge();
 }
}

//Main Class
public class FoodDeliverySystem {

 public static void main(String[] args) {

     System.out.println("===== FOOD DELIVERY SYSTEM =====");

     // Process Restaurant Order
     try {

         FoodOrder order1 =
                 new RestaurantOrder(
                         "ORD101",
                         "Dharanish",
                         "Chicken Biriyani",
                         250,
                         2
                 );

         displayOrder(order1);

     } catch (InvalidOrderException e) {

         System.out.println("Order Error: "
                 + e.getMessage());

     } finally {

         System.out.println(
                 "Restaurant order processing completed."
         );
     }

     // Process Fast Food Order
     try {

         FoodOrder order2 =
                 new FastFoodOrder(
                         "ORD102",
                         "Arun",
                         "Burger",
                         180,
                         3
                 );

         displayOrder(order2);

     } catch (InvalidOrderException e) {

         System.out.println("Order Error: "
                 + e.getMessage());

     } finally {

         System.out.println(
                 "Fast food order processing completed."
         );
     }

     // Process Premium Order
     try {

         FoodOrder order3 =
                 new PremiumOrder(
                         "ORD103",
                         "Kumar",
                         "Premium Pizza",
                         500,
                         2
                 );

         displayOrder(order3);

     } catch (InvalidOrderException e) {

         System.out.println("Order Error: "
                 + e.getMessage());

     } finally {

         System.out.println(
                 "Premium order processing completed."
         );
     }

     // Invalid Order
     try {

         FoodOrder invalidOrder =
                 new RestaurantOrder(
                         "ORD999",
                         "Test Customer",
                         "Pizza",
                         -100,
                         2
                 );

         displayOrder(invalidOrder);

     } catch (InvalidOrderException e) {

         System.out.println(
                 "\nInvalid Order Error: "
                         + e.getMessage()
         );

     } finally {

         System.out.println(
                 "Invalid order processing completed."
         );
     }

     System.out.println(
             "\nAll valid orders processed successfully."
     );
 }

 // Display order details
 public static void displayOrder(FoodOrder order) {

     System.out.println("\n------------------------------");

     System.out.println("Order ID: "
             + order.getOrderId());

     System.out.println("Customer Name: "
             + order.getCustomerName());

     System.out.println("Food Name: "
             + order.getFoodName());

     System.out.println("Price: Rs."
             + order.getPrice());

     System.out.println("Quantity: "
             + order.getQuantity());

     System.out.println("Food Cost: Rs."
             + order.calculateFoodCost());

     System.out.println("Delivery Charge: Rs."
             + order.calculateDeliveryCharge());

     System.out.println("Final Bill: Rs."
             + order.calculateFinalBill());

     System.out.println("------------------------------");
 }
}