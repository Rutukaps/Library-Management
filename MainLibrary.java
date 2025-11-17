package librarymanagement;

public class MainLibrary {

    public static void main(String[] args) {

        Library lib = new Library();

        
        lib.addBook(new Book(1, "Java Programming"));
        lib.addBook(new Book(2, "Python Basics"));
        lib.addBook(new Book(3, "Data Structures"));

       
        lib.showBooks();

        
        System.out.println("\n--- Issue Book ---");
        lib.issueBook(2);

       
        System.out.println("\n--- Return Book ---");
        lib.returnBook(2);

        
        System.out.println("\nFinal Book List:");
        lib.showBooks();
    }
}
