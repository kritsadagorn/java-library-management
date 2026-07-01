import java.sql.*;
import java.util.ArrayList;

public class BookDAO {

    // Insert หนังสือ
    public void insert(Book book) throws SQLException {
        String sql = "INSERT INTO books (title, author, is_available) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, book.title);
            stmt.setString(2, book.author);
            stmt.setBoolean(3, book.isAvailable);
            stmt.executeUpdate();
            System.out.println("เพิ่มหนังสือสำเร็จ" + book.title);
        }
    }

    // หนังสือทั้งหมด
    public ArrayList<Book> findAll() throws SQLException {
        ArrayList<Book> result = new ArrayList<>();
        String sql = "SELECT * FROM books";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Book b = new Book(rs.getInt("id"), rs.getString("title"), rs.getString("author"));
                b.isAvailable = rs.getBoolean("is_available");
                result.add(b);
            }
        }
        return result;
    }

    public Book findById(int id) throws SQLException {
        String sql = "SELECT * FROM books WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Book b = new Book(rs.getInt("id"), rs.getString("title"), rs.getString("author"));
                b.isAvailable = rs.getBoolean("is_available");
                return b;
            }
        }
        return null;
    }

    public void updateAvailability(int bookId, boolean is_available) throws SQLException {
        String sql = "UPDATE books SET is_available = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBoolean(1, is_available);
            stmt.setInt(2, bookId);
            stmt.executeUpdate();

        }

    }
}
