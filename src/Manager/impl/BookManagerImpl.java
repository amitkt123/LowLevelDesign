package Manager.impl;

import Manager.BookManager;
import entities.Books.Book;
import entities.Books.BookCategory;
import entities.Books.BookCopy;

import java.util.ArrayList;
import java.util.List;

/**
 * Author: Amit Tiwari
 * Date: 01/01/26
 * Time: 7:21 pm
 */

public class BookManagerImpl implements BookManager {
    List<BookCopy> bookCopies = new ArrayList<>();
    List<Book> books = new ArrayList<>();

    @Override
    public BookCopy addBook(BookCopy bookCopy) {
        bookCopies.add(bookCopy);
        return bookCopy;
    }

    @Override
    public BookCopy removeBook(BookCopy bookCopy) {
        bookCopies.remove(bookCopy);
        return bookCopy;
    }

    @Override
    public BookCopy updateBook(BookCopy bookCopy) {
        //todo: later
        return null;
    }

    @Override
    public BookCopy searchBookByTitle(String title) {
        return bookCopies.stream().filter(bookCopy -> bookCopy.getTitle().
                equals(title)).findFirst().orElse(null);
    }

    @Override
    public BookCopy searchBookByAuthor(String author) {
       return  bookCopies.stream().filter(book->book.getAuthor().
                equals(author)).findFirst().orElse(null);
    }

    @Override
    public List<BookCopy> searchBookByIsbn(String isbn) {
        return bookCopies.stream().filter(bookCopy ->  bookCopy.getIsbn().equals(isbn)).
                toList();
    }

    @Override
    public List<BookCopy> searchBookByCategory(BookCategory bookCategory) {
        return bookCopies.stream().filter(bookCopy -> bookCopy.
                getBookCategory().equals(bookCategory)).toList();
    }

    @Override
    public BookCopy searchBookByCopyId(Long copyId) {
        return bookCopies.stream()
                .filter(bookCopy -> bookCopy.getCopyId().equals(copyId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Book copy not found with ID: " + copyId));
    }
}
