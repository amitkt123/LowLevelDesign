package Manager.impl;

import Manager.BookManager;
import Manager.BorrowingManagement;
import Manager.UserManager;
import entities.Books.AvailabilityStatus;
import entities.Books.BookCopy;
import entities.Books.BorrowingRecord;
import entities.Books.ConditionStatus;
import entities.user.Member;
import entities.user.MemberType;
import entities.user.MembershipStatus;
import entities.user.User;
import util.FineCalculator;

import java.util.*;

/**
 * Author: Amit Tiwari
 * Date: 01/01/26
 * Time: 7:33 pm
 */

public class BorrowingManagementImpl implements BorrowingManagement {
    private BookManager bookManager;
    private UserManager userManager;
    private Map<UUID, List<BorrowingRecord>> memberBorrowingRecords;
    private static final int BORROWING_PERIOD_DAYS = 14;

    public  BorrowingManagementImpl(BookManager bookManager, UserManager userManager) {
        this.bookManager = bookManager;
        this.userManager = userManager;
        this.memberBorrowingRecords = new HashMap<>();
    }

    /*
     * They have an ACTIVE membership
     * Book copy is AVAILABLE
     * They haven't exceeded their borrowing limit (Student: 3 books, Adult: 5 books, Senior: 7 books)
     * They don't have overdue books
     * */
    @Override
    public BookCopy borrowBook(BookCopy bookCopy, User user) {
        User fetchedUser;
        try {
            fetchedUser = userManager.searchByPhone(user.getPhoneNumber());
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch user: " + e.getMessage());
        }

        // Check if user is a Member
        if (!(fetchedUser instanceof Member member)) {
            throw new RuntimeException("User is not a member. Only members can borrow books.");
        }

        // Validate membership is ACTIVE
        if (member.getMembershipStatus() != MembershipStatus.ACTIVE) {
            throw new RuntimeException("Member does not have an ACTIVE membership. Current status: " +
                member.getMembershipStatus());
        }

        // Validate book copy is AVAILABLE
        if (bookCopy.getAvailabilityStatus() != AvailabilityStatus.AVAILABLE) {
            throw new RuntimeException("Book copy is not available. Current status: " +
                bookCopy.getAvailabilityStatus());
        }

        // Check borrowing limit
        int borrowingLimit = getBorrowingLimit(member.getMemberType());
        List<BorrowingRecord> memberRecords = memberBorrowingRecords.getOrDefault(
            member.getUserId(), new ArrayList<>());

        long activeBorrowings = memberRecords.stream()
            .filter(record -> record.getStatus() == entities.Books.BorrowingStatus.ACTIVE)
            .count();

        if (activeBorrowings >= borrowingLimit) {
            throw new RuntimeException("Member has exceeded borrowing limit. Limit: " + borrowingLimit +
                ", Current active borrowings: " + activeBorrowings);
        }

        // Check for overdue books
        boolean hasOverdueBooks = memberRecords.stream()
            .anyMatch(BorrowingRecord::isOverdue);

        if (hasOverdueBooks) {
            throw new RuntimeException("Member has overdue books. Please return them before borrowing new books.");
        }

        // Create borrowing record
        Calendar calendar = Calendar.getInstance();
        Date borrowDate = calendar.getTime();
        calendar.add(Calendar.DAY_OF_MONTH, BORROWING_PERIOD_DAYS);
        Date dueDate = calendar.getTime();

        BorrowingRecord record = new BorrowingRecord(member, bookCopy, borrowDate, dueDate);
        memberRecords.add(record);
        memberBorrowingRecords.put(member.getUserId(), memberRecords);

        // Update book copy availability
        bookCopy.setAvailabilityStatus(AvailabilityStatus.BORROWED);

        return bookCopy;
    }

    private int getBorrowingLimit(MemberType memberType) {
        return switch (memberType) {
            case ADULT -> 5;
            case SENIOR -> 7;
            case TEACHER -> 10;
            default -> 3;
        };
    }

    @Override
    public BookCopy returnBook(BookCopy bookCopy, User user, ConditionStatus conditionStatus) {
        User fetchedUser;
        try {
            fetchedUser = userManager.searchByPhone(user.getPhoneNumber());
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch user: " + e.getMessage());
        }

        // Check if user is a Member
        if (!(fetchedUser instanceof Member member)) {
            throw new RuntimeException("User is not a member. Only members can return books.");
        }

        // Get member's borrowing records
        List<BorrowingRecord> records = memberBorrowingRecords.get(member.getUserId());
        if (records == null || records.isEmpty()) {
            throw new RuntimeException("No borrowing records found for this member.");
        }

        // Find the specific active borrowing record for this book copy
        BorrowingRecord targetRecord = null;
        for (BorrowingRecord record : records) {
            if (record.getBookCopy().getCopyId().equals(bookCopy.getCopyId()) &&
                record.getStatus() == entities.Books.BorrowingStatus.ACTIVE) {
                targetRecord = record;
                break;
            }
        }

        if (targetRecord == null) {
            throw new RuntimeException("No active borrowing record found for this book copy.");
        }

        // Calculate fine if overdue
        double fine = 0;
        if (targetRecord.isOverdue()) {
            fine = FineCalculator.calcFine(targetRecord.getDueDate(), bookCopy);
            System.out.println("Book is overdue. Fine to pay: $" + fine);
        }

        // Update borrowing record
        targetRecord.setReturnDate(new Date());
        targetRecord.setStatus(entities.Books.BorrowingStatus.RETURNED);

        // Update book condition and availability
        bookCopy.setConditionStatus(conditionStatus);
        bookCopy.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);

        return bookCopy;
    }

    @Override
    public BookCopy reserveBooks(BookCopy bookCopy, User user) {
        return null;
    }
}
