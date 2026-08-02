import java.time.LocalDate;
import java.util.*;

public class Librarian {
    private static final ArrayList<Book> books = new ArrayList<>();
    private static final ArrayList<User> users = new ArrayList<>();
    private static final ArrayList<BookRecord> bookRecords = new ArrayList<>();


    public static void initialize(){
        books.add(new Book("7 WONDERS","JAMES", 5, true, "FICTION"));
        books.add(new Book("RICH DAD AND POOR DAD","ALLURI", 10, true, "SCIENCE"));
        books.add(new Book("SPIDER-MAN","RAJU", 15, true, "HISTORY"));

        users.add(new User("Akshith","25CSB0A42"));
        users.add(new User("Ram","25CSB0A43"));
        users.add(new User("Ravi","25CSB0A44"));
    }

    public static Book searchBook(String author,String category,String bookId){
        for(Book b : books){
            if(b.author.contains(author) && b.category.toUpperCase().contains(category.toUpperCase()) && b.bookId.toUpperCase().contains(bookId.toUpperCase())){
                return b;
            }
        }

        return null;
    }

    public static void addBook(String bookName,String author,int copies,boolean isAvailable, String category){
        Book status = Librarian.searchBook(author,category,"");
        if (status == null) {
            books.add(new Book(bookName, author, copies, isAvailable, category));
        }else{
            status.copies += copies;
        }

        System.out.println("Book added successfully.");
    }

    public static boolean validateUser(String name,String id){
        for(User u : users){
            if(u.name.toUpperCase().contains(name.toUpperCase()) && u.id.toUpperCase().equals(id.toUpperCase())){
                return true;
            }
        }
        return false;
    }

    public static void viewBooks(String category){
        for(Book b : books){
            if(!category.equals("") && b.category.toUpperCase().contains(category.toUpperCase())){
                System.out.println("Author : " + b.author + "Copies : " + b.copies + "Book ID : " + b.bookId);
            }else{
                System.out.println("Author : " + b.author + "Copies : " + b.copies + "Book ID : " + b.bookId);
            }
        }
    }

    public static void borrowBook(String author,String category,String bookId,String userName,String userId){
        Book status = Librarian.searchBook(author,category,bookId);

        if(status != null && status.isAvailable){
            status.copies -= 1;
            if(status.copies == 0){
                status.isAvailable = false;
            }
            LocalDate issueDate = LocalDate.now();
            LocalDate dueDate =issueDate.plusDays(30);
            bookRecords.add(new BookRecord(status.bookName,status.author,status.category,status.bookId,userName,userId,issueDate,dueDate));
            System.out.println("Here is your book.Please return it within 30 days.");
        }else{
            System.out.println("The specified book is not available for borrowing.");
        }

    }

    private static BookRecord searchBookRecord(String bookName,String author,String category,String bookId,String userName,String userId){
        for(BookRecord br : bookRecords){
            if(br.bookName.toUpperCase().equals(bookName.toUpperCase()) && br.author.toUpperCase().equals(author.toUpperCase()) && br.category.toUpperCase().equals(category.toUpperCase()) && br.bookId.toUpperCase().equals(bookId.toUpperCase()) && br.userName.toUpperCase().equals(userName.toUpperCase()) && br.userId.toUpperCase().equals(userId.toUpperCase())){
                return br;
            }
        }
        return null;
    }

    private static int calculateFine(int days){
        int fine = 0;
        for(int i = 0;i<days;i++){
            fine += i/7 + 1;
        }
        return fine;
    }

    public static void returnBook(String bookName,String author,String category,String bookId,String userName,String userId){
        BookRecord status = Librarian.searchBookRecord(bookName,author,category,bookId,userName,userId);
        if(status != null){
            LocalDate today = LocalDate.now();
            if(today.isAfter(status.dueDate)){
                int days = (int)(today.toEpochDay() - status.dueDate.toEpochDay());
                System.out.println("You have returned the book late by " + days + " days.");
                int fine = Librarian.calculateFine(days);
                System.out.println("You have to pay a fine of Rs." + fine);
            }
            for(Book b : books){
                if(b.bookName.toUpperCase().equals(bookName.toUpperCase()) && b.author.toUpperCase().equals(author.toUpperCase()) && b.category.toUpperCase().equals(category.toUpperCase()) && b.bookId.toUpperCase().equals(bookId.toUpperCase())){
                    b.copies += 1;
                    if(b.copies > 0){
                        b.isAvailable = true;
                    }
                }
            }
            bookRecords.remove(status);
        }else{
            System.out.println("The specified book record does not exist. Please check the details and try again.");
        }
    }
}
