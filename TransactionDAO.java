package libary;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class TransactionDAO {
static void recordIssue(int bookId, int memberId){
    String SQL = "INSERT INTO transactions (book_id, member_id) VALUES (?, ?)";

    try(Connection conn = DBConnection.getConnection();
        PreparedStatement psmt = conn.prepareStatement(SQL)){
        psmt.setInt(1, bookId);
        psmt.setInt(2, memberId);
        psmt.executeUpdate();

    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
}
static boolean returnRecord(int bookId,int memberId){
    String SQL = "UPDATE transactions\n" +
            "SET return_date = current_date\n" +
            "WHERE book_id = ? AND member_id = ? AND return_date IS NULL";

    try(Connection conn = DBConnection.getConnection();
    PreparedStatement psmt = conn.prepareStatement(SQL)){
        psmt.setInt(1, bookId);
        psmt.setInt(2, memberId);
        return psmt.executeUpdate() == 1;

    } catch (SQLException e) {
        throw new RuntimeException(e);
    }

}
    static ArrayList<Transaction> findBorrowedByMember(int memberId){
    ArrayList<Transaction> list = new ArrayList<>();

    String SQL = "select  id, book_id, member_id, issue_date, return_date from transactions where member_id =? AND return_date is null";

    try(Connection conn = DBConnection.getConnection();
    PreparedStatement psmt = conn.prepareStatement(SQL)){
        psmt.setInt(1,memberId);

        try(ResultSet rs = psmt.executeQuery()){
            while(rs.next()){
                Transaction transaction = new Transaction(
                        rs.getInt("member_id"),
                        rs.getInt("book_id"),
                        rs.getInt("id"),
                        rs.getObject("issue_date", LocalDate.class),
                        rs.getObject("return_date", LocalDate.class)

                );
                list.add(transaction);
            }

        }

    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
    return list;
    }
}
