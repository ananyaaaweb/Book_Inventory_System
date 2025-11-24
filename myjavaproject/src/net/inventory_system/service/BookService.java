package inventory_system.service;

import inventory_system.model.Book;
import inventory_system.repository.InventoryRepository;

import java.util.List;
import java.util.Optional;

/**
 * Handles the core CRUD business logic for the Book Inventory.
 * All operations interact with the in-memory 'books' list and trigger
 * the repository for persistence.
 */
public class BookService {

    private final InventoryRepository repository;
    private List<Book> books;
    private int nextBookId;

    public BookService() {
        this.repository = new InventoryRepository();
        this.books = repository.loadInventory();
        // Determine the next available ID from the loaded data
        this.nextBookId = books.stream()
                .mapToInt(Book::getId)
                .max()
                .orElse(0) + 1;
        
        // Add initial data if empty for demonstration
        if (this.books.isEmpty()) {
            addInitialData();
        }
    }

    // --- C: Create Operation ---
    /**
     * Creates and adds a new book to the inventory.
     */
    public void addBook(String title, String author, String isbn, int quantity) {
        Book newBook = new Book(nextBookId++, title, author, isbn, quantity);
        books.add(newBook);
        repository.saveInventory(books); // Persist changes
    }

    // --- R: Read Operations ---
    /**
     * Reads all books in the inventory.
     */
    public List<Book> getAllBooks() {
        return books;
    }

    /**
     * Reads a single book by its ID.
     */
    public Optional<Book> getBookById(int id) {
        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst();
    }
    
    // --- U: Update Operation ---
    /**
     * Updates the details of an existing book by its ID.
     * @return true if update was successful, false otherwise.
     */
    public boolean updateBook(int id, String title, String author, String isbn, int quantity) {
        Optional<Book> bookOpt = getBookById(id);
        
        if (bookOpt.isPresent()) {
            Book book = bookOpt.get();
            book.setTitle(title);
            book.setAuthor(author);
            book.setIsbn(isbn);
            book.setQuantity(quantity);
            
            repository.saveInventory(books); // Persist changes
            return true;
        }
        return false;
    }

    // --- D: Delete Operation ---
    /**
     * Removes a book from the inventory by its ID.
     * @return true if the book was deleted, false otherwise.
     */
    public boolean deleteBook(int id) {
        boolean removed = books.removeIf(b -> b.getId() == id);
        if (removed) {
            repository.saveInventory(books); // Persist changes
        }
        return removed;
    }
    
    // Helper method to setup initial example data
    private void addInitialData() {
        System.out.println("Adding initial sample data...");
        // Example Books:
        addBook("The Secret Garden", "Frances Hodgson Burnett", "9780140367807", 10); // ID will be 1
        addBook("1984", "George Orwell", "9780451524935", 5); // ID will be 2
        addBook("Pride and Prejudice", "Jane Austen", "9780141439518", 12); // ID will be 3
    }
}