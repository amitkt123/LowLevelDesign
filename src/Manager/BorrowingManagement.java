package Manager;

import entities.Books.BookCopy;
import entities.Books.ConditionStatus;
import entities.user.User;

/**
 * Author: Amit Tiwari
 * Date: 01/01/26
 * Time: 4:27 pm
 */

public interface BorrowingManagement {
    public BookCopy borrowBook(BookCopy bookCopy, User user);
    public BookCopy returnBook(BookCopy bookCopy, User user, ConditionStatus conditionStatus);
    public BookCopy reserveBooks(BookCopy bookCopy, User user);
}
