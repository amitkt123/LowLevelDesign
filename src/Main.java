import Manager.BookManager;
import Manager.BorrowingManagement;
import Manager.UserManager;
import Manager.impl.BookManagerImpl;
import Manager.impl.BorrowingManagementImpl;
import Manager.impl.UserManagerImpl;
import entities.Books.*;
import entities.user.*;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static UserManager userManager;
    private static BookManager bookManager;
    private static BorrowingManagement borrowingManagement;
    private static Scanner scanner;

    public static void main(String[] args) {
        // Initialize managers
        userManager = new UserManagerImpl();
        bookManager = new BookManagerImpl();
        borrowingManagement = new BorrowingManagementImpl(bookManager, userManager);
        scanner = new Scanner(System.in);

        // Add some sample data
        initializeSampleData();

        // Main menu loop
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> memberManagementMenu();
                case 2 -> bookManagementMenu();
                case 3 -> borrowBook();
                case 4 -> returnBook();
                case 5 -> reserveBook();
                case 6 -> searchMenu();
                case 0 -> {
                    System.out.println("Thank you for using the Library Management System!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n========================================");
        System.out.println("  LIBRARY MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Member Management");
        System.out.println("2. Book Management");
        System.out.println("3. Borrow a Book");
        System.out.println("4. Return a Book");
        System.out.println("5. Reserve a Book");
        System.out.println("6. Search");
        System.out.println("0. Exit");
        System.out.println("========================================");
    }

    private static void memberManagementMenu() {
        System.out.println("\n--- MEMBER MANAGEMENT ---");
        System.out.println("1. Add New Member");
        System.out.println("2. Search Member by Phone");
        System.out.println("3. Search Member by Email");
        System.out.println("4. Search Member by Name");
        System.out.println("0. Back to Main Menu");

        int choice = getIntInput("Enter your choice: ");

        switch (choice) {
            case 1 -> addMember();
            case 2 -> searchMemberByPhone();
            case 3 -> searchMemberByEmail();
            case 4 -> searchMemberByName();
            case 0 -> {}
            default -> System.out.println("Invalid choice.");
        }
    }

    private static void addMember() {
        System.out.println("\n--- ADD NEW MEMBER ---");
        scanner.nextLine(); // consume newline

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter address: ");
        String address = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        System.out.println("Select Member Type:");
        System.out.println("1. STUDENT (Limit: 3 books)");
        System.out.println("2. ADULT (Limit: 5 books)");
        System.out.println("3. SENIOR (Limit: 7 books)");
        System.out.println("4. TEACHER (Limit: 10 books)");
        int typeChoice = getIntInput("Enter choice: ");

        MemberType memberType = switch (typeChoice) {
            case 2 -> MemberType.ADULT;
            case 3 -> MemberType.SENIOR;
            case 4 -> MemberType.TEACHER;
            default -> MemberType.STUDENT;
        };

        Member member = new Member(name, email, address, phone, MembershipStatus.ACTIVE, memberType);
        userManager.addMember(member);

        System.out.println("\nMember added successfully!");
        System.out.println("Member ID: " + member.getUserId());
        System.out.println("Member Type: " + memberType);
    }

    private static void searchMemberByPhone() {
        scanner.nextLine(); // consume newline
        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        try {
            User user = userManager.searchByPhone(phone);
            displayUserInfo(user);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchMemberByEmail() {
        scanner.nextLine(); // consume newline
        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        try {
            User user = userManager.searchByEmail(email);
            displayUserInfo(user);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchMemberByName() {
        scanner.nextLine(); // consume newline
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        try {
            List<User> users = userManager.searchByUserName(name);
            if (users.isEmpty()) {
                System.out.println("No members found with that name.");
            } else {
                System.out.println("\nFound " + users.size() + " member(s):");
                for (User user : users) {
                    displayUserInfo(user);
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void displayUserInfo(User user) {
        System.out.println("\n--- MEMBER INFORMATION ---");
        System.out.println("User ID: " + user.getUserId());
        System.out.println("Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Phone: " + user.getPhoneNumber());
        System.out.println("Address: " + user.getAddress());
        if (user instanceof Member member) {
            System.out.println("Member Type: " + member.getMemberType());
            System.out.println("Membership Status: " + member.getMembershipStatus());
        }
        System.out.println("-------------------------");
    }

    private static void bookManagementMenu() {
        System.out.println("\n--- BOOK MANAGEMENT ---");
        System.out.println("1. Add New Book");
        System.out.println("2. Search Book by Title");
        System.out.println("3. Search Book by Author");
        System.out.println("4. Search Book by ISBN");
        System.out.println("5. Search Book by Category");
        System.out.println("0. Back to Main Menu");

        int choice = getIntInput("Enter your choice: ");

        switch (choice) {
            case 1 -> addBook();
            case 2 -> searchBookByTitle();
            case 3 -> searchBookByAuthor();
            case 4 -> searchBookByISBN();
            case 5 -> searchBookByCategory();
            case 0 -> {}
            default -> System.out.println("Invalid choice.");
        }
    }

    private static void addBook() {
        System.out.println("\n--- ADD NEW BOOK ---");
        scanner.nextLine(); // consume newline

        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Enter publisher: ");
        String publisher = scanner.nextLine();

        System.out.print("Enter published year: ");
        String publishedDate = scanner.nextLine();

        int quantity = getIntInput("Enter quantity: ");

        System.out.println("Select Book Category:");
        System.out.println("1. FICTION");
        System.out.println("2. NONFICTION");
        System.out.println("3. CHILDREN");
        System.out.println("4. ADULT");
        System.out.println("5. HINDI");
        System.out.println("6. ENGLISH");
        int catChoice = getIntInput("Enter choice: ");

        BookCategory category = switch (catChoice) {
            case 2 -> BookCategory.NONFICTION;
            case 3 -> BookCategory.CHILDREN;
            case 4 -> BookCategory.ADULT;
            case 5 -> BookCategory.HINDI;
            case 6 -> BookCategory.ENGLISH;
            default -> BookCategory.FICTION;
        };

        long copyId = System.currentTimeMillis();
        Date purchaseDate = new Date();
        BookCopy bookCopy = new BookCopy(copyId, purchaseDate, ConditionStatus.NEW,
                isbn, title, author, quantity, category, publisher, publishedDate);

        bookManager.addBook(bookCopy);
        System.out.println("\nBook added successfully!");
        System.out.println("Copy ID: " + copyId);
    }

    private static void searchBookByTitle() {
        scanner.nextLine(); // consume newline
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        try {
            BookCopy book = bookManager.searchBookByTitle(title);
            displayBookInfo(book);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchBookByAuthor() {
        scanner.nextLine(); // consume newline
        System.out.print("Enter author name: ");
        String author = scanner.nextLine();

        try {
            BookCopy book = bookManager.searchBookByAuthor(author);
            displayBookInfo(book);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchBookByISBN() {
        scanner.nextLine(); // consume newline
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        try {
            List<BookCopy> books = bookManager.searchBookByIsbn(isbn);
            if (books.isEmpty()) {
                System.out.println("No books found with that ISBN.");
            } else {
                System.out.println("\nFound " + books.size() + " book(s):");
                for (BookCopy book : books) {
                    displayBookInfo(book);
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchBookByCategory() {
        System.out.println("\nSelect Category:");
        System.out.println("1. FICTION");
        System.out.println("2. NONFICTION");
        System.out.println("3. CHILDREN");
        System.out.println("4. ADULT");
        System.out.println("5. HINDI");
        System.out.println("6. ENGLISH");
        int catChoice = getIntInput("Enter choice: ");

        BookCategory category = switch (catChoice) {
            case 2 -> BookCategory.NONFICTION;
            case 3 -> BookCategory.CHILDREN;
            case 4 -> BookCategory.ADULT;
            case 5 -> BookCategory.HINDI;
            case 6 -> BookCategory.ENGLISH;
            default -> BookCategory.FICTION;
        };

        try {
            List<BookCopy> books = bookManager.searchBookByCategory(category);
            if (books.isEmpty()) {
                System.out.println("No books found in that category.");
            } else {
                System.out.println("\nFound " + books.size() + " book(s):");
                for (BookCopy book : books) {
                    displayBookInfo(book);
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void displayBookInfo(BookCopy book) {
        System.out.println("\n--- BOOK INFORMATION ---");
        System.out.println("Copy ID: " + book.getCopyId());
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("ISBN: " + book.getIsbn());
        System.out.println("Publisher: " + book.getPublisher());
        System.out.println("Published: " + book.getPublishedDate());
        System.out.println("Category: " + book.getBookCategory());
        System.out.println("Condition: " + book.getConditionStatus());
        System.out.println("Availability: " + book.getAvailabilityStatus());
        System.out.println("Quantity: " + book.getQuantity());
        System.out.println("------------------------");
    }

    private static void borrowBook() {
        System.out.println("\n--- BORROW BOOK ---");
        scanner.nextLine(); // consume newline

        System.out.print("Enter your phone number: ");
        String phone = scanner.nextLine().trim();

        System.out.print("Enter book copy ID: ");
        String copyIdInput = scanner.nextLine().trim().replaceAll("\"", "");

        try {
            long copyId = Long.parseLong(copyIdInput);
            User user = userManager.searchByPhone(phone);
            BookCopy bookCopy = findBookByCopyId(copyId);

            if (bookCopy == null) {
                System.out.println("Book copy not found.");
                return;
            }

            BookCopy result = borrowingManagement.borrowBook(bookCopy, user);
            System.out.println("\nBook borrowed successfully!");
            System.out.println("Please return within 14 days.");
            displayBookInfo(result);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid copy ID format. Please enter a valid number.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void returnBook() {
        System.out.println("\n--- RETURN BOOK ---");
        scanner.nextLine(); // consume newline

        System.out.print("Enter your phone number: ");
        String phone = scanner.nextLine().trim();

        System.out.print("Enter book copy ID: ");
        String copyIdInput = scanner.nextLine().trim().replaceAll("\"", "");

        try {
            long copyId = Long.parseLong(copyIdInput);

            System.out.println("Select book condition:");
            System.out.println("1. NEW");
            System.out.println("2. GOOD");
            System.out.println("3. FAIR");
            System.out.println("4. LOST");
            int condChoice = getIntInput("Enter choice: ");

            ConditionStatus condition = switch (condChoice) {
                case 1 -> ConditionStatus.NEW;
                case 3 -> ConditionStatus.FAIR;
                case 4 -> ConditionStatus.LOST;
                default -> ConditionStatus.GOOD;
            };

            User user = userManager.searchByPhone(phone);
            BookCopy bookCopy = findBookByCopyId(copyId);

            if (bookCopy == null) {
                System.out.println("Book copy not found.");
                return;
            }

            BookCopy result = borrowingManagement.returnBook(bookCopy, user, condition);
            System.out.println("\nBook returned successfully!");
            displayBookInfo(result);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid copy ID format. Please enter a valid number.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void reserveBook() {
        System.out.println("\n--- RESERVE BOOK ---");
        scanner.nextLine(); // consume newline

        System.out.print("Enter your phone number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter book copy ID: ");
        long copyId = Long.parseLong(scanner.nextLine());

        try {
            User user = userManager.searchByPhone(phone);
            BookCopy bookCopy = findBookByCopyId(copyId);

            if (bookCopy == null) {
                System.out.println("Book copy not found.");
                return;
            }

            BookCopy result = borrowingManagement.reserveBooks(bookCopy, user);
            System.out.println("\nBook reserved successfully!");
            displayBookInfo(result);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchMenu() {
        System.out.println("\n--- SEARCH ---");
        System.out.println("1. Search Members");
        System.out.println("2. Search Books");
        System.out.println("0. Back to Main Menu");

        int choice = getIntInput("Enter your choice: ");

        switch (choice) {
            case 1 -> memberManagementMenu();
            case 2 -> bookManagementMenu();
            case 0 -> {}
            default -> System.out.println("Invalid choice.");
        }
    }

    private static BookCopy findBookByCopyId(long copyId) {
        return bookManager.searchBookByCopyId(copyId);
    }

    private static void initializeSampleData() {
        System.out.println("Initializing sample data...");

        // Add sample members
        Member student = new Member("John Doe", "john@example.com", "123 Main St",
                "1234567890", MembershipStatus.ACTIVE, MemberType.STUDENT);
        Member teacher = new Member("Jane Smith", "jane@example.com", "456 Oak Ave",
                "9876543210", MembershipStatus.ACTIVE, MemberType.TEACHER);

        userManager.addMember(student);
        userManager.addMember(teacher);

        // Add sample books
        BookCopy book1 = new BookCopy(1001L, new Date(), ConditionStatus.NEW,
                "978-0-123456-78-9", "The Great Gatsby", "F. Scott Fitzgerald", 5,
                BookCategory.FICTION, "Scribner", "1925");

        BookCopy book2 = new BookCopy(1002L, new Date(), ConditionStatus.NEW,
                "978-0-987654-32-1", "To Kill a Mockingbird", "Harper Lee", 3,
                BookCategory.FICTION, "J.B. Lippinco" +
                "" +
                "tt & Co.", "1960");

        BookCopy book3 = new BookCopy(1003L, new Date(), ConditionStatus.NEW,
                "978-0-111111-11-1", "Java Programming", "Herbert Schildt", 4,
                BookCategory.NONFICTION, "McGraw Hill", "2020");

        bookManager.addBook(book1);
        bookManager.addBook(book2);
        bookManager.addBook(book3);

        System.out.println("Sample data initialized successfully!");
        System.out.println("Sample Members: John Doe (1234567890), Jane Smith (9876543210)");
        System.out.println("Sample Books: Copy IDs 1001, 1002, 1003");
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Invalid input. " + prompt);
        }
        return scanner.nextInt();
    }
}