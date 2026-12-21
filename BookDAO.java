package libary;

import java.sql.*;
import java.util.ArrayList;

public class BookDAO {
    static void addBook(Book book) {
        String SQL = "INSERT INTO books(title, author, total_copies, available_copies) VALUES(?,?,?,?) ";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psmt = conn.prepareStatement(SQL)) {
            psmt.setString(1, book.getTitle());
            psmt.setString(2, book.getAuthor());
            psmt.setInt(3, book.getTotalCopies());
            psmt.setInt(4, book.getAvailableCopies());
            psmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static ArrayList<Book> getAllBooks() {
        ArrayList<Book> list = new ArrayList<>();
        String SQL = "SELECT id, title, author, total_copies, available_copies FROM books";

        try (Connection conn = DBConnection.getConnection();

             PreparedStatement psmt = conn.prepareStatement(SQL);
             ResultSet rs = psmt.executeQuery()) {

            while (rs.next()) {
                Book book = new Book(
                        rs.getString("author"),
                        rs.getString("title"),
                        rs.getInt("total_copies"),
                        rs.getInt("available_copies"),
                        rs.getInt("id")
                );
                list.add(book);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    static ArrayList<Book> searchBooksByTitle(String keyword) {
        ArrayList<Book> list = new ArrayList<>();
        String SQL = "SELECT id, title, author, total_copies, available_copies FROM books WHERE title ILIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psmt = conn.prepareStatement(SQL)) {

            psmt.setString(1, "%" + keyword + "%");

            try (ResultSet rs = psmt.executeQuery()) {
                while (rs.next()) {
                    Book book = new Book(
                            rs.getString("author"),
                            rs.getString("title"),
                            rs.getInt("total_copies"),
                            rs.getInt("available_copies"),
                            rs.getInt("id")
                    );
                    list.add(book);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    static ArrayList<Book> searchBooksByAuthor(String keyword) {
        ArrayList<Book> author = new ArrayList<>();
        String SQL = "SELECT id, title, author, total_copies, available_copies FROM books WHERE author ILIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psmt = conn.prepareStatement(SQL)) {

            psmt.setString(1, "%" + keyword + "%");

            try (ResultSet rs = psmt.executeQuery()) {
                while (rs.next()) {
                    Book book = new Book(
                            rs.getString("author"),
                            rs.getString("title"),
                            rs.getInt("total_copies"),
                            rs.getInt("available_copies"),
                            rs.getInt("id")
                    );
                    author.add(book);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return author;
    }

    static Book findById(int id) {
        String SQL = "SELECT id, title, author, total_copies, available_copies FROM books WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psmt = conn.prepareStatement(SQL)) {

            psmt.setInt(1, id);

            try (ResultSet rs = psmt.executeQuery()) {
                if (rs.next()) {
                    return new Book(
                            rs.getString("author"),
                            rs.getString("title"),
                            rs.getInt("total_copies"),
                            rs.getInt("available_copies"),
                            rs.getInt("id")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    static boolean updateAvailableCopies(int id, int newCount) {
        String SQL = "UPDATE books SET available_copies = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psmt = conn.prepareStatement(SQL)) {

            psmt.setInt(1, newCount);
            psmt.setInt(2, id);

            return psmt.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}


