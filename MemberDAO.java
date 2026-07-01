import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberDAO {

    public void insert(Member member) throws SQLException {
        String sql = "INSERT INTO members (name, email) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, member.name);
            stmt.setString(2, member.email);
            stmt.executeUpdate();
            System.out.println("สร้างผู้ใช้" + member.name + "|" + member.email + "สำเร็จแล้ว");
        }
    }

    public ArrayList<Member> findAll() throws SQLException {
        ArrayList<Member> result = new ArrayList<>();
        String sql = "SELECT * FROM members";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Member m = new Member(rs.getInt("id"), rs.getString("name"), rs.getString("email"));
                result.add(m);
            }
            return result;
        }
    }

    public Member findById(int id) throws SQLException {
        String sql = "SELECT * FROM members WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Member m = new Member(rs.getInt("id"), rs.getString("name"), rs.getString("email"));
                return m;
            }
            return null;
        }
    }
}
