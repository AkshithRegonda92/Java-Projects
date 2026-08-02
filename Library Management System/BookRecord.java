import java.time.LocalDate;

public class BookRecord {
    public String bookName;
    public String author;
    public String category;
    public String bookId;
    public String userName;
    public String userId;
    public LocalDate issueDate;
    public LocalDate dueDate;

    BookRecord(String bookName,String author,String category,String bookId,String userName,String userId,LocalDate issueDate,LocalDate dueDate){
        this.bookName = bookName;
        this.author = author;
        this.category = category;
        this.bookId = bookId;
        this.userName = userName;
        this.userId = userId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }
}
