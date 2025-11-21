// Book.java
public class Book implements Comparable<Book> {
    
    private final String title;
    private final String author;
    private final int quantity;

    public Book(String title, String author, int quantity) {
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }

    // Getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return title + " (" + quantity + " cuốn)";
    }

    @Override
    public int compareTo(Book other) {
        // So sánh theo Tiêu đề
        return this.title.compareTo(other.title);
    }
}