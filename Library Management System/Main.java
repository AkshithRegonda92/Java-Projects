import java.util.*;

class Main{

    public static void displayMenu(){
        System.out.println("==========Available Actions==========");
        System.out.println("1. Add Book");
        System.out.println("2. Search Book");
        System.out.println("3. View Books");
        System.out.println("4. Borrow Book");
        System.out.println("5. Return Book");
        System.out.println("6. Exit");
        System.out.println("Enter your choice : ");
    }
    public static void main(String[] args){
        String userName;
        String userId;
        Scanner s = new Scanner(System.in);

        Librarian.initialize();

        while(true){
            System.out.println("Enter your name : ");
            userName = s.nextLine();
            System.out.println("Enter your ID : ");
            userId = s.nextLine();

            boolean exists = Librarian.validateUser(userName,userId);

            if(exists){
                Main.displayMenu();
                break;
            }else System.out.println("Please Enter valid details");
        }

        while(true){
            System.out.println("Enter your choice : ");
            int choice = s.nextInt();
            s.nextLine();
            switch(choice){
                case 1: {
                    System.out.println("Enter Book Name : ");
                    String bookName = s.nextLine();
                    System.out.println("Enter Author Name : ");
                    String author = s.nextLine();
                    System.out.println("Enter Number of Copies : ");
                    int copies = s.nextInt();
                    s.nextLine();
                    System.out.println("Enter Category : ");
                    String category = s.nextLine();
                    Librarian.addBook(bookName,author,copies,true,category);
                    break;
                }
                case 2: {
                    System.out.println("Enter Author Name : ");
                    String author = s.nextLine();
                    System.out.println("Enter Category : ");
                    String category = s.nextLine();
                    System.out.println("Enter Book ID (otherwise press enter): ");
                    String bookId = s.nextLine();

                    Book status = Librarian.searchBook(author,category,bookId);
                    if(status != null){
                        System.out.println("Book Found");
                        System.out.println("Book Name : " + status.bookName);
                        System.out.println("Author : " + status.author);
                        System.out.println("Category : " + status.category);
                        System.out.println("Book ID : " + status.bookId);
                        System.out.println("Copies Available : " + status.copies);
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;
                }
                case 3: {
                    System.out.println("Enter Category (otherwise press enter): ");
                    String category = s.nextLine();
                    Librarian.viewBooks(category);
                    break;
                }
                case 4: {
                    System.out.println("Enter Author Name : ");
                    String author = s.nextLine();
                    System.out.println("Enter Category : ");
                    String category = s.nextLine();
                    System.out.println("Enter Book ID : ");
                    String bookId = s.nextLine();

                    Librarian.borrowBook(author,category,bookId,userName,userId);
                    break;
                }
                case 5: {
                    System.out.println("Enter Book Name : ");
                    String bookName = s.nextLine();
                    System.out.println("Enter Author Name : ");
                    String author = s.nextLine();
                    System.out.println("Enter Category : ");
                    String category = s.nextLine();
                    System.out.println("Enter Book ID : ");
                    String bookId = s.nextLine();

                    Librarian.returnBook(bookName,author,category,bookId,userName,userId);
                    break;
                }
                case 6: {
                    System.out.println("Exiting the program.");
                    s.close();
                    return;
                }
                default: {
                    System.out.println("Invalid choice. Please try again.");
                    break;
                }
            }
        }

    }
}