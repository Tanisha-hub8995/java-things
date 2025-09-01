// Base class Product
class Product {
    int productId;
    String productName;
    double price;

    public Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    void displayInfo() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
    }

    final void returnPolicy() {
        System.out.println("Return Policy: Products can be returned within 30 days of purchase.");
    }

    void applyDiscount(double percentage) {
        price *= (1 - percentage / 100);
        System.out.println("Discount applied: " + percentage + "%");
    }

    void applyDiscount(double percentage, boolean festiveOffer) {
        if (festiveOffer) {
            price *= (1 - (percentage + 5) / 100);
            System.out.println("Festive offer applied: " + (percentage + 5) + "%");
        } else {
            applyDiscount(percentage);
        }
    }

    boolean isExpensive() {
        return price > 10000;
    }
}

// Electronics class
class Electronics extends Product {
    String brand;

    public Electronics(int productId, String productName, double price, String brand) {
        super(productId, productName, price);
        this.brand = brand;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Brand: " + brand);
    }
}

// MobilePhone class
class MobilePhone extends Electronics {
    String os;

    public MobilePhone(int productId, String productName, double price, String brand, String os) {
        super(productId, productName, price, brand);
        this.os = os;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("OS: " + os);
    }
}

// Clothing class
class Clothing extends Product {
    String size;

    public Clothing(int productId, String productName, double price, String size) {
        super(productId, productName, price);
        this.size = size;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Size: " + size);
    }
}

// Grocery class
class Grocery extends Product {
    String expiryDate;

    public Grocery(int productId, String productName, double price, String expiryDate) {
        super(productId, productName, price);
        this.expiryDate = expiryDate;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Expiry Date: " + expiryDate);
    }
}

public class Main {
    public static void main(String[] args) {
        MobilePhone mobilePhone = new MobilePhone(1, "iPhone 14", 99999, "Apple", "iOS");
        mobilePhone.displayInfo();
        mobilePhone.returnPolicy();
        mobilePhone.applyDiscount(10);
        mobilePhone.applyDiscount(10, true);
        System.out.println("Is expensive: " + mobilePhone.isExpensive());

        Clothing clothing = new Clothing(2, "T-Shirt", 500, "L");
        clothing.displayInfo();

        Grocery grocery = new Grocery(3, "Milk", 50, "2024-09-30");
        grocery.displayInfo();
    }
}