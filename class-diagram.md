# Library Management System - Class Diagram

```mermaid
classDiagram
    %% Entity Classes
    class User {
        -String name
        -String email
        -String address
        -String phoneNumber
        -UUID userId
        +User(name, email, address, phoneNumber)
        +getName() String
        +getEmail() String
        +getAddress() String
        +getPhoneNumber() String
        +getUserId() UUID
    }

    class Member {
        -MembershipStatus membershipStatus
        -MemberType memberType
        +Member(name, email, address, phoneNumber, membershipStatus, memberType)
        +getMembershipStatus() MembershipStatus
        +setMembershipStatus(membershipStatus) void
        +getMemberType() MemberType
    }

    class Book {
        -String title
        -String author
        -String isbn
        -int quantity
        -BookCategory bookCategory
        -String publisher
        -String publishedDate
        +Book(title, author, isbn, quantity, bookCategory, publisher, publishedDate)
        +getTitle() String
        +getAuthor() String
        +getIsbn() String
        +getQuantity() int
        +setQuantity(quantity) void
        +getBookCategory() BookCategory
        +getPublisher() String
        +getPublishedDate() String
        +setPublisher(publisher) void
        +setPublishedDate(publishedDate) void
    }

    class BookCopy {
        -Long copyId
        -Date purchaseDate
        -ConditionStatus conditionStatus
        -AvailabilityStatus availabilityStatus
        +BookCopy(copyId, purchaseDate, conditionStatus, isbn, title, author, quantity, bookCategory, publisher, publishedDate)
        +getCopyId() Long
        +getPurchaseDate() Date
        +getConditionStatus() ConditionStatus
        +setConditionStatus(conditionStatus) void
        +getAvailabilityStatus() AvailabilityStatus
        +setAvailabilityStatus(availabilityStatus) void
    }

    class BorrowingRecord {
        -UUID recordId
        -Member member
        -BookCopy bookCopy
        -Date borrowDate
        -Date dueDate
        -Date returnDate
        -BorrowingStatus status
        +BorrowingRecord(member, bookCopy, borrowDate, dueDate)
        +getRecordId() UUID
        +getMember() Member
        +getBookCopy() BookCopy
        +getBorrowDate() Date
        +getDueDate() Date
        +getReturnDate() Date
        +setReturnDate(returnDate) void
        +getStatus() BorrowingStatus
        +setStatus(status) void
        +isOverdue() boolean
    }

    %% Enums
    class MemberType {
        <<enumeration>>
        STUDENT
        ADULT
        SENIOR
        TEACHER
    }

    class MembershipStatus {
        <<enumeration>>
        ACTIVE
        SUSPENDED
        EXPIRED
    }

    class BookCategory {
        <<enumeration>>
        CHILDREN
        ADULT
        FICTION
        NONFICTION
        HINDI
        ENGLISH
    }

    class ConditionStatus {
        <<enumeration>>
        NEW
        GOOD
        FAIR
        LOST
    }

    class AvailabilityStatus {
        <<enumeration>>
        AVAILABLE
        BORROWED
        RESERVED
        MAINTENANCE
    }

    class BorrowingStatus {
        <<enumeration>>
        ACTIVE
        RETURNED
        OVERDUE
        LOST
    }

    %% Manager Interfaces
    class UserManager {
        <<interface>>
        +addMember(member) void
        +deleteMember(member) void
        +searchByUserName(userName) List~User~
        +searchByEmail(email) User
        +searchByPhone(phone) User
        +searchbyMemberId(memberId) User
    }

    class BookManager {
        <<interface>>
        +addBook(bookCopy) BookCopy
        +removeBook(bookCopy) BookCopy
        +updateBook(bookCopy) BookCopy
        +searchBookByTitle(title) BookCopy
        +searchBookByAuthor(author) BookCopy
        +searchBookByIsbn(isbn) List~BookCopy~
        +searchBookByCategory(bookCategory) List~BookCopy~
        +searchBookByCopyId(copyId) BookCopy
    }

    class BorrowingManagement {
        <<interface>>
        +borrowBook(bookCopy, user) BookCopy
        +returnBook(bookCopy, user, conditionStatus) BookCopy
        +reserveBooks(bookCopy, user) BookCopy
    }

    %% Manager Implementations
    class UserManagerImpl {
        -List~User~ users
        +UserManagerImpl()
        +UserManagerImpl(users)
        +addMember(member) void
        +deleteMember(member) void
        +searchByUserName(userName) List~User~
        +searchByEmail(email) User
        +searchByPhone(phone) User
        +searchbyMemberId(memberId) User
    }

    class BookManagerImpl {
        -List~BookCopy~ bookCopies
        -List~Book~ books
        +addBook(bookCopy) BookCopy
        +removeBook(bookCopy) BookCopy
        +updateBook(bookCopy) BookCopy
        +searchBookByTitle(title) BookCopy
        +searchBookByAuthor(author) BookCopy
        +searchBookByIsbn(isbn) List~BookCopy~
        +searchBookByCategory(bookCategory) List~BookCopy~
        +searchBookByCopyId(copyId) BookCopy
    }

    class BorrowingManagementImpl {
        -BookManager bookManager
        -UserManager userManager
        -Map~UUID, List~BorrowingRecord~~ memberBorrowingRecords
        -int BORROWING_PERIOD_DAYS$
        +BorrowingManagementImpl(bookManager, userManager)
        +borrowBook(bookCopy, user) BookCopy
        +returnBook(bookCopy, user, conditionStatus) BookCopy
        +reserveBooks(bookCopy, user) BookCopy
        -getBorrowingLimit(memberType) int
    }

    %% Utility Classes
    class FineCalculator {
        <<utility>>
        +calcFine(dueDate, bookCopy)$ double
    }

    %% Main Application
    class Main {
        -UserManager userManager$
        -BookManager bookManager$
        -BorrowingManagement borrowingManagement$
        -Scanner scanner$
        +main(args)$ void
        -displayMainMenu()$ void
        -memberManagementMenu()$ void
        -bookManagementMenu()$ void
        -addMember()$ void
        -addBook()$ void
        -borrowBook()$ void
        -returnBook()$ void
        -reserveBook()$ void
        -searchMemberByPhone()$ void
        -searchMemberByEmail()$ void
        -searchMemberByName()$ void
        -searchBookByTitle()$ void
        -searchBookByAuthor()$ void
        -searchBookByISBN()$ void
        -searchBookByCategory()$ void
        -displayUserInfo(user)$ void
        -displayBookInfo(book)$ void
        -findBookByCopyId(copyId)$ BookCopy
        -initializeSampleData()$ void
        -getIntInput(prompt)$ int
    }

    %% Relationships - Inheritance
    Member --|> User : extends
    BookCopy --|> Book : extends

    %% Relationships - Composition/Aggregation
    Member --> MemberType : has
    Member --> MembershipStatus : has
    Book --> BookCategory : has
    BookCopy --> ConditionStatus : has
    BookCopy --> AvailabilityStatus : has
    BorrowingRecord --> Member : has
    BorrowingRecord --> BookCopy : has
    BorrowingRecord --> BorrowingStatus : has

    %% Relationships - Implementation
    UserManagerImpl ..|> UserManager : implements
    BookManagerImpl ..|> BookManager : implements
    BorrowingManagementImpl ..|> BorrowingManagement : implements

    %% Relationships - Dependencies
    UserManagerImpl --> User : manages
    BookManagerImpl --> BookCopy : manages
    BookManagerImpl --> Book : manages
    BorrowingManagementImpl --> BookManager : uses
    BorrowingManagementImpl --> UserManager : uses
    BorrowingManagementImpl --> BorrowingRecord : creates
    BorrowingManagementImpl --> FineCalculator : uses

    Main --> UserManager : uses
    Main --> BookManager : uses
    Main --> BorrowingManagement : uses
    Main --> UserManagerImpl : instantiates
    Main --> BookManagerImpl : instantiates
    Main --> BorrowingManagementImpl : instantiates
```

## Diagram Explanation

### Entity Layer
- **User**: Base class representing any user in the system
- **Member**: Extends User, represents library members with membership details
- **Book**: Base class for book information
- **BookCopy**: Extends Book, represents physical copies with availability tracking
- **BorrowingRecord**: Tracks borrowing transactions

### Enum Types
- **MemberType**: Different member categories (STUDENT, ADULT, SENIOR, TEACHER)
- **MembershipStatus**: Member account status
- **BookCategory**: Book classification
- **ConditionStatus**: Physical condition of books
- **AvailabilityStatus**: Current availability state
- **BorrowingStatus**: Status of borrowing transactions

### Manager Layer (Business Logic)
- **UserManager**: Interface for user/member operations
- **BookManager**: Interface for book/copy operations
- **BorrowingManagement**: Interface for borrowing operations
- **UserManagerImpl**: Implementation of user management
- **BookManagerImpl**: Implementation of book management
- **BorrowingManagementImpl**: Implementation of borrowing logic with validation

### Utility Layer
- **FineCalculator**: Calculates fines for overdue books

### Presentation Layer
- **Main**: Console-based user interface with menu system

## Key Design Patterns
1. **Interface-Implementation Pattern**: Separates contracts from implementations
2. **Inheritance**: User → Member, Book → BookCopy
3. **Composition**: BorrowingRecord contains Member and BookCopy
4. **Dependency Injection**: BorrowingManagementImpl receives managers via constructor