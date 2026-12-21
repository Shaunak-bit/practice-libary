package libary;

public class Library {
    static String issueBook(int bookId, int memberId) {
        Member member = MemberDAO.findById(memberId);

        if (member == null) {
            return "Member not found";
        }

        Book book = BookDAO.findById(bookId);

        if (book == null) {
            return "book not found";
        }
        if (!book.isAvailable()) {
            return "no copy left";
        }
        book.borrowCopy();
        BookDAO.updateAvailableCopies(book.getid(), book.getAvailableCopies());
        TransactionDAO.recordIssue(bookId, memberId);
        return "Book issued";
    }

    static String returnBook(int bookId, int memberId) {
        {
            boolean returned = TransactionDAO.returnRecord(bookId, memberId);

            if (!returned) {
                return "This member doesn't have that book";
            }
            Book book = BookDAO.findById(bookId);
            if (book == null) {
                return "no book was given by this id";
            }
            book.returnBook();
            BookDAO.updateAvailableCopies(book.getid(), book.getAvailableCopies());
            return "Book returned";

        }
    }
}
