import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;

    public Library() {
        this.books = new ArrayList<>();
    }

    // Add a book to the library
    public void addBook(Book book) {
        // Check if ID is unique
        for (Book b : books) {
            if (b.getId() == book.getId()) {
                System.out.println("Error: A book with ID " + book.getId() + " already exists!");
                return;
            }
        }
        books.add(book);
        System.out.println("Book added successfully: " + book.getTitle());
    }

    // View all books
    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("The library is currently empty. No books to display.");
            return;
        }
        System.out.println("\n---------------------------------- Library Books ----------------------------------");
        for (Book book : books) {
            System.out.println(book);
        }
        System.out.println("-----------------------------------------------------------------------------------");
    }

    // Search book by title (case-insensitive substring match)
    public void searchBook(String title) {
        boolean found = false;
        System.out.println("\nSearch results for \"" + title + "\":");
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found matching title: \"" + title + "\"");
        }
    }

    // Issue a book by ID
    public void issueBook(int id) {
        Book book = findBookById(id);
        if (book == null) {
            System.out.println("Error: Book with ID " + id + " not found.");
            return;
        }

        if (book.isAvailable()) {
            book.setAvailable(false);
            System.out.println("Success: Book \"" + book.getTitle() + "\" has been issued.");
        } else {
            System.out.println("Error: Book already issued.");
        }
    }

    // Return a book by ID
    public void returnBook(int id) {
        Book book = findBookById(id);
        if (book == null) {
            System.out.println("Error: Book with ID " + id + " not found.");
            return;
        }

        if (!book.isAvailable()) {
            book.setAvailable(true);
            System.out.println("Success: Book \"" + book.getTitle() + "\" has been returned and is now available.");
        } else {
            System.out.println("Info: Book \"" + book.getTitle() + "\" is already available in the library.");
        }
    }

    // Helper method to find a book by its ID
    private Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }
}
