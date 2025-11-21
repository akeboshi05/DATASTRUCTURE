// OrderAppUI.java (English Translation)
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import javax.swing.border.TitledBorder;

public class OrderAppUI extends JFrame {

    private final OrderProcessor processor;
    private final JTextArea statusArea;
    private final JList<String> queueList;
    private final DefaultListModel<String> queueListModel;

    private final JTextField customerNameField;
    private final JTextField shippingAddressField;

    // Sample Books
    private final Book bookA = new Book("The Alchemist", "Paulo Coelho", 1);
    private final Book bookB = new Book("The Godfather", "Mario Puzo", 2);
    private final Book bookC = new Book("How to Win Friends and Influence People", "Dale Carnegie", 1);

    private Order lastProcessedOrder = null;

    // CONSTRUCTOR & SYSTEM INITIALIZATION
    public OrderAppUI() {
        processor = new OrderProcessor();
        statusArea = new JTextArea(5, 80);
        queueListModel = new DefaultListModel<>();
        queueList = new JList<>(queueListModel);
        customerNameField = new JTextField();
        shippingAddressField = new JTextField();

        setTitle("Online Bookstore Order Processor (Java Swing)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout(15, 15));

        setupUIComponents();

        setSize(1200, 700);
        setLocationRelativeTo(null);
        setVisible(true);

        addSampleOrders();
    }

    private void addSampleOrders() {
        Order order101 = new Order(101, "Nguyen Van A", "Ho Chi Minh City", 
                                     new LinkedList<>(Arrays.asList(bookC, bookA, bookB)));
        Order order102 = new Order(102, "Tran Thi B", "Hanoi", 
                                     new LinkedList<>(Arrays.asList(bookA, bookC)));

        processor.placeOrder(order101);
        processor.placeOrder(order102);
        updateQueueDisplay();
        statusArea.append("System ready.\n");
    }

    private void setupUIComponents() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 0, 15));
        mainPanel.setBackground(new Color(245, 245, 245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH; 
        gbc.insets = new Insets(0, 7, 0, 7); 
        gbc.weighty = 1.0; 

        // --- Column 1: New Order Placement (Enqueue) ---
        gbc.gridx = 0;
        gbc.weightx = 0.25; 
        mainPanel.add(stylePanel(createOrderPlacementPanel()), gbc);

        // --- Column 2: Order Processing (Queue, Stack & Sort) ---
        gbc.gridx = 1;
        gbc.weightx = 0.50; 
        mainPanel.add(stylePanel(createProcessingPanel()), gbc);

        // --- Column 3: Order Tracking (Search) ---
        gbc.gridx = 2;
        gbc.weightx = 0.25; 
        mainPanel.add(stylePanel(createSearchPanel()), gbc);

        add(mainPanel, BorderLayout.CENTER);

        statusArea.setEditable(false);
        statusArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(statusArea);

        scrollPane.setPreferredSize(new Dimension(1200, 150));
        add(scrollPane, BorderLayout.SOUTH);
    }

    private JPanel stylePanel(JPanel content) {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        wrapper.setBackground(Color.WHITE);

        wrapper.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        wrapper.add(content, BorderLayout.CENTER);
        return wrapper;
    }

    private void addComponent(JPanel panel, Component component) {
        if (component instanceof JComponent jc) {
            jc.setAlignmentX(Component.LEFT_ALIGNMENT);
        }
        panel.add(component);
        panel.add(Box.createVerticalStrut(8));
    }

    private String formatBookList(List<Book> books) {
        StringBuilder sb = new StringBuilder();
        sb.append(" [\n");
        for (Book book : books) {
            sb.append("      - ").append(book.getTitle()).append(" (Qty: ").append(book.getQuantity()).append(")\n");
        }
        sb.append("    ]");
        return sb.toString();
    }

    private void updateQueueDisplay() {
        queueListModel.clear();
        for (Order order : processor.getOrderQueue()) {
            queueListModel.addElement(order.toString());
        }
    }

    private JPanel createOrderPlacementPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);

        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEmptyBorder(),
            "1. Place New Order (Enqueue)",
            TitledBorder.LEFT, TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 14),
            new Color(50, 50, 50)
        ));

        addComponent(panel, new JLabel("Customer Name:"));
        addComponent(panel, customerNameField);
        addComponent(panel, new JLabel("Shipping Address:"));
        addComponent(panel, shippingAddressField);

        addComponent(panel, Box.createVerticalStrut(20));
        addComponent(panel, new JLabel("Books (Default: 2 sample books)", SwingConstants.CENTER));
        addComponent(panel, Box.createVerticalStrut(20));

        JButton placeOrderButton = new JButton("ADD TO QUEUE");
        placeOrderButton.setBackground(new Color(0, 123, 255));
        placeOrderButton.setForeground(Color.WHITE);
        placeOrderButton.setFont(new Font("Arial", Font.BOLD, 14));
        placeOrderButton.addActionListener(this::placeOrderAction);

        addComponent(panel, placeOrderButton);

        return panel;
    }

    @SuppressWarnings("unused")
    private void placeOrderAction(ActionEvent e) {
        String name = customerNameField.getText();
        String address = shippingAddressField.getText();

        if (name.isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both Name and Address.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int newId = 1000 + (int) (Math.random() * 999);

        List<Book> newBooks = new LinkedList<>(Arrays.asList(bookA, bookC));

        Order newOrder = new Order(newId, name, address, newBooks);
        processor.placeOrder(newOrder);

        statusArea.append("Added Order ID: " + newId + "\n");
        updateQueueDisplay();

        customerNameField.setText("");
        shippingAddressField.setText("");
    }

    private JPanel createProcessingPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.add(new JLabel("2. Order Processing (Queue, Stack & Sort)", SwingConstants.LEFT), BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(queueList);
        panel.add(scroll, BorderLayout.CENTER);

        // Layout for Dequeue, Sort, and Rollback buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 8, 5)); 

        JButton processButton = new JButton("DEQUEUE & PROCESS");
        processButton.setBackground(new Color(40, 167, 69));
        processButton.setForeground(Color.WHITE);
        processButton.setFont(new Font("Arial", Font.BOLD, 12));
        processButton.addActionListener(this::processOrderAction);
        buttonPanel.add(processButton);

        JButton sortButton = new JButton("SORT BOOKS (Insertion)");
        sortButton.setBackground(new Color(255, 193, 7));
        sortButton.setForeground(Color.BLACK);
        sortButton.setFont(new Font("Arial", Font.BOLD, 12));
        sortButton.addActionListener(this::sortBooksAction);
        buttonPanel.add(sortButton);
        
        // NEW BUTTON: ROLLBACK (Stack LIFO)
        JButton rollbackButton = new JButton("ROLLBACK (LIFO)");
        rollbackButton.setBackground(new Color(220, 53, 69)); 
        rollbackButton.setForeground(Color.WHITE);
        rollbackButton.setFont(new Font("Arial", Font.BOLD, 12));
        rollbackButton.addActionListener(this::rollbackAction); // Link to new method
        buttonPanel.add(rollbackButton); 

        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    @SuppressWarnings("unused")
    private void processOrderAction(ActionEvent e) {
        lastProcessedOrder = processor.processNextOrder();
        if (lastProcessedOrder != null) {
            statusArea.append("\n--- START PROCESSING ---\n");
            statusArea.append("Dequeued Order ID: " + lastProcessedOrder.getOrderId() + "\n");
            statusArea.append("  Books before sorting: " + formatBookList(lastProcessedOrder.getBooks()) + "\n");
        } else {
            statusArea.append("Queue is empty. Cannot Dequeue.\n");
        }
        updateQueueDisplay();
    }
    
    // NEW METHOD: Handles the Rollback event
    @SuppressWarnings("unused")
    private void rollbackAction(ActionEvent e) {
        Order rolledBackOrder = processor.rollbackLastProcessedOrder();
        if (rolledBackOrder != null) {
            statusArea.append("↩️ Rolled back Order ID: " + rolledBackOrder.getOrderId() + " to the front of the Queue.\n");
        } else {
            statusArea.append("❌ No processed orders found in the Stack to rollback (Stack is empty).\n");
        }
        updateQueueDisplay(); // Refresh the queue list display
        lastProcessedOrder = null; // Reset the last processed order
    }


    @SuppressWarnings("unused")
    private void sortBooksAction(ActionEvent e) {
        if (lastProcessedOrder != null) {
            processor.insertionSortBooks(lastProcessedOrder.getBooks());
            statusArea.append("Books sorted for Order " + lastProcessedOrder.getOrderId() + ".\n");
            statusArea.append("  Books after sorting: " + formatBookList(lastProcessedOrder.getBooks()) + "\n");
            statusArea.append("--------------------\n");
        } else {
            JOptionPane.showMessageDialog(this, "Please 'Dequeue & Process' an order first.", "Sorting Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.add(new JLabel("3. Order Tracking (Linear Search)", SwingConstants.LEFT), BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        JTextField searchField = new JTextField();

        JButton searchButton = new JButton("SEARCH (Linear Search)");
        searchButton.setBackground(new Color(23, 162, 184));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFont(new Font("Arial", Font.BOLD, 14));

        inputPanel.add(new JLabel("Enter Order ID:"), BorderLayout.NORTH);
        inputPanel.add(searchField, BorderLayout.CENTER);
        inputPanel.add(searchButton, BorderLayout.SOUTH);

        JTextArea resultArea = new JTextArea(10, 10);
        resultArea.setEditable(false);
        JScrollPane resultScroll = new JScrollPane(resultArea);

        searchButton.addActionListener(e -> {
            try {
                int searchId = Integer.parseInt(searchField.getText());
                Order found = processor.linearSearchOrder(searchId);

                resultArea.setText("");
                if (found != null) {
                    resultArea.append("✅ Order ID " + searchId + " found:\n");
                    resultArea.append("Customer: " + found.getCustomerName() + "\n");
                    resultArea.append("Status: " + found.getStatus() + "\n");
                } else {
                    resultArea.append("❌ Order ID: " + searchId + " not found in the queue.\n");
                }
            } catch (NumberFormatException ex) {
                resultArea.setText("Error: Order ID must be an integer.");
            }
        });

        panel.add(inputPanel, BorderLayout.CENTER);
        panel.add(resultScroll, BorderLayout.SOUTH);
        return panel;
    }

    @SuppressWarnings("unused")
    public static void main(String[] args) {
        SwingUtilities.invokeLater(OrderAppUI::new);
    }
}