package librarymanagement;

import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

   
    public void addBook(Book b) {
        books.add(b);
    }

    
    public void issueBook(int bookId) {
        for (Book b : books) {
            if (b.getId() == bookId) {
                if (!b.isIssued()) {
                    b.issueBook();
                    System.out.println("Book issued successfully: " + b.getTitle());
                } else {
                    System.out.println("Book is already issued!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

   
    public void returnBook(int bookId) {
        for (Book b : books) {
            if (b.getId() == bookId) {
                if (b.isIssued()) {
                    b.returnBook();
                    System.out.println("Book returned successfully: " + b.getTitle());
                } else {
                    System.out.println("Book was not issued!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

   
    public void showBooks() {
        System.out.println("\n------ Book List ------");
        for (Book b : books) {
            System.out.println(
                b.getId() + " - " + b.getTitle() +
                " | Issued: " + b.isIssued()
            );
        }
    }
}
