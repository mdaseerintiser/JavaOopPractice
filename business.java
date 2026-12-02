
import java.util.ArrayList;

// Product Class
class Product {
    private int id;
    private String productName;
    private double pricePerUnit;

    Product(int id, String productName, double pricePerUnit) {
        this.id = id;
        this.productName = productName;
        this.pricePerUnit = pricePerUnit;
    }

    // Getter and Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPricePerUnit() {
        return pricePerUnit;
    }

    public void setPricePerUnit(double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }
}

// ShoppingCart Class
class ShoppingCart {
    private int cartId;
    private int userId;
    private ArrayList<Product> productList;

    ShoppingCart(int cartId, int userId) {
        this.cartId = cartId;
        this.userId = userId;
        this.productList = new ArrayList<>();
    }

    // Getter and Setter
    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public ArrayList<Product> getProductList() {
        return productList;
    }

    public void setProductList(ArrayList<Product> productList) {
        this.productList = productList;
    }

    // Create Cart
    public void createCart(Product product) {
        productList.add(product);
        System.out.println(product.getProductName() + " added to cart.");
    }
}

// Payment Class
class Payment {
    private int paymentId;
    private double totalAmount;
    private String status;

    Payment(int paymentId) {
        this.paymentId = paymentId;
        this.totalAmount = 0;
        this.status = "Pending";
    }

    // Getter and Setter
    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Calculate Price
    public double calculatePrice(ShoppingCart cart) {
        totalAmount = 0;

        for (Product p : cart.getProductList()) {
            totalAmount += p.getPricePerUnit();
        }

        return totalAmount;
    }

    // Make Payment
    public void makePayment() {
        status = "Paid";
        System.out.println("Payment Successful!");
    }
}

// Customer Class
class Customer {
    private int userId;
    private String name;
    private String phoneNo;

    Customer(int userId, String name, String phoneNo) {
        this.userId = userId;
        this.name = name;
        this.phoneNo = phoneNo;
    }

    // Getter and Setter
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    // Register User
    public void registerUser() {
        System.out.println("Customer Registered Successfully!");
        System.out.println("Name: " + name);
        System.out.println("User ID: " + userId);
        System.out.println("Phone: " + phoneNo);
    }
}

// Main Class
public class business {
    public static void main(String[] args) {

        // Create Customer
        Customer customer = new Customer(
                101, "Rahim", "01712345678");

        customer.registerUser();

        System.out.println("----------------------");

        // Create Products
        Product p1 = new Product(1, "Laptop", 50000);
        Product p2 = new Product(2, "Mouse", 500);
        Product p3 = new Product(3, "Keyboard", 1000);

        // Create Shopping Cart
        ShoppingCart cart = new ShoppingCart(201, customer.getUserId());

        cart.createCart(p1);
        cart.createCart(p2);
        cart.createCart(p3);

        System.out.println("----------------------");

        // Create Payment
        Payment payment = new Payment(301);

        // Calculate Total Price
        double total = payment.calculatePrice(cart);

        System.out.println("Total Amount: " + total);

        // Make Payment
        payment.makePayment();

        System.out.println("Payment ID: " + payment.getPaymentId());
        System.out.println("Payment Status: " + payment.getStatus());
    }
}
