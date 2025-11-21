// Order.java
import java.util.List;

public class Order {
    
    private final int orderId;
    private final String customerName;
    private final String shippingAddress; 
    private final List<Book> books;
    
    private String status; 

    public Order(int orderId, String customerName, String shippingAddress, List<Book> books) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.shippingAddress = shippingAddress;
        this.books = books;
        this.status = "Pending"; // Default status
    }

    // Getters and Setters
    public int getOrderId() { return orderId; }
    public List<Book> getBooks() { return books; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCustomerName() { return customerName; }
    public String getShippingAddress() { return shippingAddress; } 

    @Override
    public String toString() {
        return "ID: " + orderId + ", Customer: " + customerName + 
                ", Number of books: " + books.size() + ", Status: " + status;
    }
}