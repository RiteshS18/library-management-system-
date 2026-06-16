import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter choice (1-6): ");

            String choiceInput = scanner.nextLine().trim();
            if (choiceInput.isEmpty()) {
                continue;
            }

            try {
                int choice = Integer.parseInt(choiceInput);
                switch (choice) {
                    case 1:
                        addBookFlow(library, scanner);
                        break;
                    case 2:
                        library.viewBooks();
                        break;
                    case 3:
                        searchBookFlow(library, scanner);
                        break;
                    case 4:
                        issueBookFlow(library, scanner);
                        break;
                    case 5:
                        returnBookFlow(library, scanner);
                        break;
                    case 6:
                        System.out.println("Exiting Library Management System. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
        scanner.close();
    }

    private static void addBookFlow(Library library, Scanner scanner) {
        System.out.println("\n--- Add a New Book ---");
        int id = -1;
        while (true) {
            System.out.print("Enter Book ID (integer): ");
            String idStr = scanner.nextLine().trim();
            try {
                id = Integer.parseInt(idStr);
                if (id <= 0) {
                    System.out.println("ID must be a positive integer.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID format. Please enter an integer.");
            }
        }

        String title = "";
        while (title.isEmpty()) {
            System.out.print("Enter Book Title: ");
            title = scanner.nextLine().trim();
            if (title.isEmpty()) {
                System.out.println("Title cannot be empty.");
            }
        }

        String author = "";
        while (author.isEmpty()) {
            System.out.print("Enter Book Author: ");
            author = scanner.nextLine().trim();
            if (author.isEmpty()) {
                System.out.println("Author cannot be empty.");
            }
        }

        library.addBook(new Book(id, title, author));
    }

    private static void searchBookFlow(Library library, Scanner scanner) {
        System.out.println("\n--- Search Book ---");
        System.out.print("Enter Book Title to search for: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Search query cannot be empty.");
            return;
        }
        library.searchBook(title);
    }

    private static void issueBookFlow(Library library, Scanner scanner) {
        System.out.println("\n--- Issue Book ---");
        System.out.print("Enter Book ID to issue: ");
        String idStr = scanner.nextLine().trim();
        try {
            int id = Integer.parseInt(idStr);
            library.issueBook(id);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format. Please enter an integer.");
        }
    }

    private static void returnBookFlow(Library library, Scanner scanner) {
        System.out.println("\n--- Return Book ---");
        System.out.print("Enter Book ID to return: ");
        String idStr = scanner.nextLine().trim();
        try {
            int id = Integer.parseInt(idStr);
            library.returnBook(id);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format. Please enter an integer.");
        }
    }
}
