import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        LibraryService lib = new LibraryService();

        try {
            System.out.println("=== หนังสือทั้งหมด ===");
            lib.listBook();

            System.out.println("\n=== Krit ยืม Harry Potter (id=1) ===");
            lib.borrowBook(1, 1);
            lib.listBook();

            System.out.println("\n=== ลองยืมซ้ำ (ควร error) ===");
            lib.borrowBook(2, 1);

            System.out.println("\n=== คืนหนังสือ ===");
            lib.returnBook(1);
            lib.listBook();

            System.out.println("\n=== ค้นหาหนังสือ 'Clean' ===");
            Book found = lib.searchBook("Clean");
            System.out.println(found);

        } catch (SQLException e) {
            System.out.println("Database error " + e.getMessage());
        }

    }
}
