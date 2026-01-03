package entities.Books;

/**
 * Author: Amit Tiwari
 * Date: 01/01/26
 * Time: 2:48 pm
 */

public class Book {
    private final String title;
    private final String author;
    private final String isbn;
    private int quantity;
    private final BookCategory bookCategory;
    private String publisher;
    private String publishedDate; //year for date
    private double price;
    public Book(String title, String author, String isbn, int quantity,
                BookCategory bookCategory, String publisher, String publishedDate) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.quantity = quantity;
        this.bookCategory = bookCategory;
        this.publisher = publisher;
        this.publishedDate = publishedDate;
        this.price = price;
    }

    public Double getPrice() {
        return price;
    }
    public String getTitle() {
        return title;
    }


    public String getPublishedDate() {
        return publishedDate;
    }

    public void setPublishedDate(String publishedDate) {
        this.publishedDate = publishedDate;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public BookCategory getBookCategory() {
        return bookCategory;
    }


    public String getAuthor() {
        return author;
    }



    public String getIsbn() {
        return isbn;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
