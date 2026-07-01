public class Loan {
    Book book;
    Member member;
    String borrowDate;
    String returnDate;

    public Loan(Book book, Member member, String borrowDate){
        this.book = book;
        this.member = member;
        this.borrowDate = borrowDate;
        this.returnDate = null;
    }

    @Override
    public String toString() {
        return "Book{title=" + book.title + ", MemberName='" + member.name + "', borrowDate='" + borrowDate + "', returnDate'" + returnDate + "'}";
    }
}
