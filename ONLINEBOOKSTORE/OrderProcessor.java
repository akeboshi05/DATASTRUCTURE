// OrderProcessor.java
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack; 

public class OrderProcessor {

    // Thuộc tính 1: QUEUE (FIFO) cho đơn hàng chờ
    private final Queue<Order> orderQueue = new LinkedList<>();
    
    // Thuộc tính 2: STACK (LIFO) cho đơn hàng đã xử lý (Phục vụ Rollback)
    private final Stack<Order> processedStack = new Stack<>(); 

    // ENQUEUE: Thêm vào cuối hàng đợi
    public void placeOrder(Order order) {
        orderQueue.add(order);
        System.out.println("✅ Order " + order.getOrderId() + " has been added to the queue (Enqueue).");
    }

    // DEQUEUE: Lấy ra khỏi đầu hàng đợi VÀ ĐẨY VÀO STACK
    public Order processNextOrder() {
        if (orderQueue.isEmpty()) {
            System.out.println("🚫 The order queue is empty.");
            return null;
        }
       
        Order order = orderQueue.poll();
        order.setStatus("Processing");
        
        // Đẩy đơn hàng vừa được xử lý vào Stack
        processedStack.push(order); 
        
        System.out.println("⚙️ Order " + order.getOrderId() + " is now being processed.");
        return order;
    }

    // STACK OPERATION: Hoàn tác đơn hàng được xử lý gần nhất (LIFO)
    public Order rollbackLastProcessedOrder() {
        if (processedStack.isEmpty()) {
            System.out.println("❌ Không có đơn hàng đã xử lý để hoàn tác.");
            return null;
        }
        
        // Lấy ra (Pop) đơn hàng được xử lý gần nhất (LIFO)
        Order lastOrder = processedStack.pop(); 
        
        // Đặt lại trạng thái
        lastOrder.setStatus("Chờ xử lý (Rollback)");
        
        // Đưa đơn hàng đã rollback trở lại đầu Queue để ưu tiên xử lý lại
        ((LinkedList<Order>) orderQueue).addFirst(lastOrder); 
        
        System.out.println("↩️ Rollback: Order " + lastOrder.getOrderId() + " returned to the front of the queue.");
        return lastOrder;
    }

    // --- Các phương thức khác ---

    public void insertionSortBooks(List<Book> books) {
        int n = books.size();
        for (int i = 1; i < n; i++) {
            Book currentBook = books.get(i);
            int j = i - 1;
            while (j >= 0 && books.get(j).compareTo(currentBook) > 0) {
                books.set(j + 1, books.get(j));
                j = j - 1;
            }
            books.set(j + 1, currentBook);
        }
        System.out.println("📚 Book list sorted using Insertion Sort.");
    }

    public Order linearSearchOrder(int orderId) {
        for (Order order : orderQueue) {
            if (order.getOrderId() == orderId) {
                return order;
            }
        }
        return null;
    }

    public Queue<Order> getOrderQueue() {
        return orderQueue;
    }
    
    public Stack<Order> getProcessedStack() {
        return processedStack;
    }
}