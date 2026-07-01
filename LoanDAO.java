import java.util.ArrayList;
import java.sql.*;

public class LoanDAO {
    public void insert(Loan loan) throws SQLException {
        String sql = "INSERT INTO loans (book_id, member_id, borrow_date) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, loan.book.id);
            stmt.setInt(2, loan.member.id);
            stmt.setDate(3, java.sql.Date.valueOf(loan.borrowDate));
            stmt.executeUpdate();
            System.out.println("บันทึกการยืมสำเร็จ");
        }
    }

    public ArrayList<Loan> findAll() throws SQLException {
        ArrayList<Loan> result = new ArrayList<>();
        String sql = """
                SELECT l.id, l.borrow_date, l.return_date,
                    b.id as book_id, b.title, b.author, b.is_available,
                    m.id as member_id, m.name, m.email
                FROM loans l
                JOIN books b ON l.book_id = b.id
                JOIN members m ON l.member_id = m.id
                """;
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Book b = new Book(rs.getInt("book_id"), rs.getString("title"), rs.getString("author"));
                b.isAvailable = rs.getBoolean("is_available");
                Member m = new Member(rs.getInt("member_id"), rs.getString("name"), rs.getString("email"));
                Loan l = new Loan(b, m, rs.getString("borrow_date"));
                l.returnDate = rs.getString("return_date");
                result.add(l);
            }
        }
        return result;
    }

    public void updateReturnDate(int bookId, String returnDate) throws SQLException {
        String sql = "UPDATE loans SET return_date = ? WHERE book_id = ? AND return_date IS NULL";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, java.sql.Date.valueOf(returnDate));
            stmt.setInt(2, bookId);
            stmt.executeUpdate();
        }
    }

}
