package util;

import entities.Books.BookCategory;
import entities.Books.BookCopy;
import entities.Books.ConditionStatus;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Objects;

/**
 * Author: Amit Tiwari
 * Date: 02/01/26
 * Time: 7:01 pm
 */

public class FineCalculator {
    public static double calcFine(Date dueDate, BookCopy bookCopy) {
        // Conversion
        LocalDate localDate = dueDate.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
        return fixedCost(bookCopy.getBookCategory(), localDate) + variableCost(bookCopy.getConditionStatus(), bookCopy);
    }
    private static double fixedCost(BookCategory bookCategory, LocalDate dueDate){
        LocalDate dateToday = LocalDate.now(); // Current date
        long daysBetween = ChronoUnit.DAYS.between(dueDate, dateToday);
        if (Objects.requireNonNull(bookCategory) == BookCategory.NONFICTION) {
            return daysBetween * 10;
        }
        return daysBetween * 5;
    }

    private static double variableCost(ConditionStatus conditionStatus, BookCopy bookCopy) {
        if(conditionStatus == ConditionStatus.NEW || conditionStatus == ConditionStatus.GOOD){
            return 0;
        }else if(conditionStatus == ConditionStatus.LOST){
            return bookCopy.getPrice();
        }else{
            return 50;
        }

    }

}