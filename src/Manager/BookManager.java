package Manager;
import entities.Books.BookCategory;
import entities.Books.BookCopy;

import java.util.List;

/**
 * Author: Amit Tiwari
 * Date: 01/01/26
 * Time: 4:24 pm
 */

public interface BookManager {
    public BookCopy addBook(BookCopy bookCopy);
    public BookCopy removeBook(BookCopy bookCopy);
    public BookCopy updateBook(BookCopy bookCopy);
    public BookCopy searchBookByTitle(String title);
    public BookCopy searchBookByAuthor(String author);
    public List<BookCopy> searchBookByIsbn(String isbn);
    public List<BookCopy> searchBookByCategory(BookCategory bookCategory);
    public BookCopy searchBookByCopyId(Long copyId);

}
