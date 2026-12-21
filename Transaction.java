package libary;

import java.time.LocalDate;

public class Transaction {
    private int id;
    private final int bookId;
    private final int memberId;
    private final LocalDate issueDate;
    private LocalDate returnDate;

    // Constructor 1: Creating a new transaction
    public Transaction(int memberId, int bookId) {
        this.memberId = memberId;
        this.bookId = bookId;
        this.issueDate = LocalDate.now();
        this.returnDate = null;
    }

    // Constructor 2: Loaded from the database (ordered to match DB columns)
    public Transaction(int memberId, int bookId,int id, LocalDate issueDate, LocalDate returnDate) {
        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
    }

    public int getId() {
        return id;
    }

    public int getBookId() {
        return bookId;
    }

    public int getMemberId() {
        return memberId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
