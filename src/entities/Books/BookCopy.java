package entities.Books;

import java.util.Date;

/**
 * Author: Amit Tiwari
 * Date: 01/01/26
 * Time: 3:50 pm
 */

public class BookCopy extends Book {
    private final Long copyId;
    private final Date purchaseDate;
    private ConditionStatus conditionStatus;
    private AvailabilityStatus availabilityStatus;

    public BookCopy(Long copyId, Date purchaseDate, ConditionStatus conditionStatus,
                    String isbn, String title, String author, int quantity,
                    BookCategory bookCategory, String publisher, String publishedDate) {

        super(title, author, isbn, quantity, bookCategory, publisher, publishedDate);
        this.copyId = copyId;
        this.purchaseDate = purchaseDate;
        this.conditionStatus = conditionStatus;
        this.availabilityStatus = AvailabilityStatus.AVAILABLE;
    }

    public Long getCopyId() {
        return copyId;
    }

    public ConditionStatus getConditionStatus() {
        return conditionStatus;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public void setConditionStatus(ConditionStatus conditionStatus) {
        this.conditionStatus = conditionStatus;
    }

    public AvailabilityStatus getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(AvailabilityStatus availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
}
