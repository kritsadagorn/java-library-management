import java.sql.SQLException;
import java.time.LocalDate;

public class LibraryService {

    private BookDAO bookDAO = new BookDAO();
    private MemberDAO memberDAO = new MemberDAO();
    private LoanDAO loanDAO = new LoanDAO();

    public void addBook(Book book) throws SQLException {
        // books.add(book);
        bookDAO.insert(book);
    }

    public void addMember(Member member) throws SQLException {
        // members.add(member);
        memberDAO.insert(member);
    }

    public void borrowBook(int memberId, int bookId) throws SQLException {
        Book book = bookDAO.findById(bookId);
        Member member = memberDAO.findById(memberId);

        if (book == null) {
            System.out.println("ไม่พบหนังสือ id=" + bookId);
            return;
        }

        if (member == null) {
            System.out.println("ไม่พบสมาชิก id=" + memberId);
            return;
        }

        if (!book.isAvailable) {
            System.out.println("หนังสือ" + book.title + " ถูกยืมไปแล้ว");
            return;
        }

        loanDAO.insert(new Loan(book, member, LocalDate.now().toString()));
        bookDAO.updateAvailability(bookId, false);
        System.out.println(member.name + " ยืม " + book.title + " สำเร็จ");
    }

    public void returnBook(int bookId) throws SQLException {
        Book book = bookDAO.findById(bookId);
        if (book == null) {
            System.out.println("ไม่พบหนังสือ id = " + bookId);
            return;
        }
        loanDAO.updateReturnDate(bookId, LocalDate.now().toString());
        bookDAO.updateAvailability(bookId, true);
        System.out.println("คืนหนังสือ" + book.title + " สำเร็จ");
    }

    public void listBook() throws SQLException {
        for (Book b : bookDAO.findAll()) {
            System.out.println(b);
        }
    }

    public Book searchBook(String keyword) throws SQLException {
        for (Book b : bookDAO.findAll()) {
            if (b.title.contains(keyword)) {
                return b;
            }
        }
        return null;
    }
}