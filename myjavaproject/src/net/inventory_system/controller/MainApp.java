package inventory_system.controller;

import inventory_system.model.Book;
import inventory_system.service.BookService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Main application class (Controller layer).
 * Handles the Command Line Interface (CLI) interaction and user input.
 */
public class MainApp {

    private final BookService bookService;
    private final Scanner scanner;

    public MainApp() {
        this.bookService = new BookService();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        System.out.println("--- Welcome to the Book Inventory Management System (CRUD Demo) ---");
        new MainApp().start();
    }

    private void start() {
        boolean running = true;
        while (running) {
            displayMenu();
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1:
                        handleCreate(); // C: Create
                        break;
                    case 2:
                        handleReadAll(); // R: Read All
                        break;
                    case 3:
                        handleReadSingle(); // R: Read Single
                        break;
                    case 4:
                        handleUpdate(); // U: Update
                        break;
                    case 5:
                        handleDelete(); // D: Delete
                        break;
                    case 6:
                        running = false;
                        System.out.println("Exiting System. All data is saved in book_inventory.dat.");
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid menu number.");
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n--- MAIN MENU (CRUD Operations) ---");
        System.out.println("1. [C] Add New Book (Create)");
        System.out.println("2. [R] View All Books (Read)");
        System.out.println("3. [R] Search Book by ID (Read Single)");
        System.out.println("4. [U] Update Book Details (Update)");
        System.out.println("5. [D] Remove Book (Delete)");
        System.out.println("6. Exit");
        System.out.print("Select an operation: ");
    }

    // --- C: Create Operation ---
    private void handleCreate() {
        System.out.println("\n--- ADD NEW BOOK ---");
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Author: ");
        String author = scanner.nextLine();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Quantity: ");
        
        try {
            int quantity = Integer.parseInt(scanner.nextLine().trim());
            bookService.addBook(title, author, isbn, quantity);
            System.out.println("SUCCESS: Book added to inventory.");
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Quantity must be a whole number.");
        }
    }

    // --- R: Read All Operation ---
    private void handleReadAll() {
        List<Book> books = bookService.getAllBooks();
        System.out.println("\n--- ENTIRE INVENTORY ---");
        if (books.isEmpty()) {
            System.out.println("The inventory is currently empty.");
        } else {
            books.forEach(System.out::println);
        }
    }
    
    // --- R: Read Single Operation ---
    private void handleReadSingle() {
        System.out.print("\nEnter the ID of the book to search: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Optional<Book> bookOpt = bookService.getBookById(id);
            
            if (bookOpt.isPresent()) {
                System.out.println("\n--- BOOK FOUND ---");
                System.out.println(bookOpt.get());
            } else {
                System.out.println("ERROR: Book with ID " + id + " not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a numerical ID.");
        }
    }

    // --- U: Update Operation ---
    private void handleUpdate() {
        handleReadAll(); // Show all books first
        System.out.print("\nEnter the ID of the book to UPDATE: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Optional<Book> bookOpt = bookService.getBookById(id);
            
            if (bookOpt.isPresent()) {
                Book book = bookOpt.get();
                System.out.println("\n-- Updating Book ID: " + id + " --");
                
                // Prompt for new values, using existing values as defaults if input is blank
                System.out.printf("Title (Current: %s): ", book.getTitle());
                String title = scanner.nextLine();
                if (title.isBlank()) title = book.getTitle();
                
                System.out.printf("Author (Current: %s): ", book.getAuthor());
                String author = scanner.nextLine();
                if (author.isBlank()) author = book.getAuthor();
                
                System.out.printf("ISBN (Current: %s): ", book.getIsbn());
                String isbn = scanner.nextLine();
                if (isbn.isBlank()) isbn = book.getIsbn();
                
                System.out.printf("Quantity (Current: %d). Enter new quantity or leave blank: ", book.getQuantity());
                String qtyStr = scanner.nextLine();
                int quantity;
                if (qtyStr.isBlank()) {
                    quantity = book.getQuantity();
                } else {
                    quantity = Integer.parseInt(qtyStr.trim());
                }

                if (bookService.updateBook(id, title, author, isbn, quantity)) {
                    System.out.println("SUCCESS: Book ID " + id + " details updated.");
                }
            } else {
                System.out.println("ERROR: Book with ID " + id + " not found. Cannot update.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. ID and Quantity must be whole numbers.");
        }
    }
    
    // --- D: Delete Operation ---
    private void handleDelete() {
        handleReadAll(); // Show all books first
        System.out.print("\nEnter the ID of the book to REMOVE: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            
            if (bookService.deleteBook(id)) {
                System.out.println("SUCCESS: Book ID " + id + " removed from inventory.");
            } else {
                System.out.println("ERROR: Book with ID " + id + " not found. Cannot remove.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a numerical ID.");
        }
    }
}