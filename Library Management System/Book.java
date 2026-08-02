public class Book {
    public String bookName;
    public String author;
    public int copies;
    public boolean isAvailable;
    public String bookId;
    public String category;

    Book(String bookName,String author,int copies,boolean isAvailable,String category){
        this.bookName = bookName;
        this.author = author;
        this.copies = copies;
        this.isAvailable = isAvailable;
        this.bookId = "123";
        this.category = category;
    }
}
