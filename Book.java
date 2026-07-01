public class Book {
    int id;
    String title;
    String author;
    boolean isAvailable;

    public Book(int id, String title, String author){
        // isAvailable ควรเริ่มต้นเป็นอะไร ตอนหนังสือยังไม่มีใครยืม?
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    @Override
    public String toString() {
        return "Book{id=" + id + ", title='" + title + "', author='" + author + "', available=" + isAvailable + "}";
    }
}
