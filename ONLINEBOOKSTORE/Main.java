// Main.java
import java.util.Arrays;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        
        OrderProcessor processor = new OrderProcessor();
        System.out.println("--- SYSTEM INITIALIZATION & DATA STRUCTURE DEMO ---");

        // 1. Create Book objects
        // Assuming Book.java implements Comparable based on a certain property (e.g., ID or Title)
        Book bookA = new Book("The Alchemist", "Paulo Coelho", 1);
        Book bookB = new Book("The Godfather", "Mario Puzo", 2);
        Book bookC = new Book("How to Win Friends and Influence People", "Dale Carnegie", 1);

        // 2. Place Orders (Enqueue)
        Order order101 = new Order(101, "Nguyen Van A", "Ho Chi Minh City",
                                     new LinkedList<>(Arrays.asList(bookC, bookA, bookB)));
        Order order102 = new Order(102, "Tran Thi B", "Hanoi",
                                     new LinkedList<>(Arrays.asList(bookA, bookC)));

        processor.placeOrder(order101); // Enqueue 101
        processor.placeOrder(order102); // Enqueue 102

        System.out.println("\n--- ORDER PROCESSING (Dequeue & Sort) ---");
        
        // Dequeue 101 (FIFO - First-In, First-Out)
        Order processedOrder1 = processor.processNextOrder(); 
        
        if (processedOrder1 != null) {
            System.out.println("📝 Books before sorting (101): " + processedOrder1.getBooks());
            
            // Apply Insertion Sort to the list of books in Order 101
            processor.insertionSortBooks(processedOrder1.getBooks());
            System.out.println("📝 Books after sorting (101): " + processedOrder1.getBooks());
        }
        
        // Dequeue 102 (The next in line)
        Order processedOrder2 = processor.processNextOrder(); 
        System.out.println("\n--- PROCESSING ORDER " + processedOrder2.getOrderId() + " ---");


        System.out.println("\n--- ROLLBACK (Stack LIFO Demo) ---");
        // Rollback the last processed order (which is 102)
        processor.rollbackLastProcessedOrder(); 
        
        // Check if 102 has returned to the front of the Queue
        System.out.println("\n--- CHECKING QUEUE AFTER ROLLBACK ---");
        Order checkOrder = processor.processNextOrder(); // Get the next order
        System.out.println("✅ Dequeued the newest order: " + checkOrder.getOrderId()); // Should be 102
        

        System.out.println("\n--- SEARCHING FOR ORDER (Linear Search) ---");
        // Search for an order that no longer exists in the Queue (it was processed)
        int searchId = 101; 
        Order foundOrder = processor.linearSearchOrder(searchId); 

        if (foundOrder != null) {
            System.out.println("🔍 Found Order " + searchId + ": " + foundOrder.getCustomerName());
        } else {
            System.out.println("❌ Order ID: " + searchId + " not found (It was processed or rolled back).");
        }
    }
}