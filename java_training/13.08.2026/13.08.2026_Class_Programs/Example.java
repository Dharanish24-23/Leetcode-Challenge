package day2;

abstract class Product {

    int productid;
    String productname;
    double price;

    Product(int productid, String productname, double price) {
        this.productid = productid;
        this.productname = productname;
        this.price = price;
    }

    // Abstract method
    abstract double calculateDiscount();

    // Concrete method
    double calculateFinalPrice() {
        return price - calculateDiscount();
    }

    void displayDetails() {
        System.out.println("id: " + productid);
        System.out.println("name: " + productname);
        System.out.println("price: " + price);
        System.out.println("discount: " + calculateDiscount());
        System.out.println("final price: " + calculateFinalPrice());
    }
}

class Electronics extends Product {

    Electronics(int productid, String productname, double price) {
        super(productid, productname, price);
    }

    @Override
    double calculateDiscount() {
        return price * 10 / 100;
    }
}

public class Example {

    public static void main(String[] args) {

        Product p=new Electronics(123, "Laptop", 55000);

        p.displayDetails();
    }
}