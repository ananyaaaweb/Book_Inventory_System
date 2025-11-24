📚 Java CLI Book Inventory Management System (CRUD Demo)

This is a beginner-level Java project designed to demonstrate the fundamental principles of CRUD (Create, Read, Update, Delete) operations, coupled with object-based data persistence using Java Serialization.

The application runs entirely on the Command Line Interface (CLI) and maintains a record of books in an inventory.

✨ Features

The system allows users to perform all four essential data management operations:

Create: Add a new book record with details (Title, Author, ISBN, Quantity).

Read (All): View a complete list of all books currently in the inventory.

Read (Single): Search for and display a single book by its unique ID.

Update: Modify the details (Title, Author, Quantity, etc.) of an existing book using its ID.

Delete: Remove a book record permanently from the system using its ID.

Persistence: All changes are automatically saved to a local file (book_inventory.dat) and are loaded when the application restarts.

🏗️ Project Structure (Layered Architecture)

The project utilizes a standard layered architecture to maintain Separation of Concerns (SoC), which is a key concept in Object-Oriented Programming (OOP) 

.

File / Package

Layer

Responsibility

model/Book.java

Model

Defines the data entity and its properties (e.g., ID, title).

repository/InventoryRepository.java

Persistence

Handles all low-level Input/Output (I/O) operations, specifically saving and loading the data via Java Serialization.

service/BookService.java

Business Logic

Contains the core CRUD logic and manages the list of books in memory. Interacts with the Repository layer.

controller/MainApp.java

Controller / View

The entry point (main method) that handles user input (CLI) and displays output. Interacts with the Service layer.

🚀 How to Run the Project

Prerequisites

Java Development Kit (JDK 11 or newer)

Visual Studio Code with the Extension Pack for Java installed.

Steps

Clone or Download: Get the project files onto your local machine.

Setup Folders: Ensure your local file system exactly matches the required package structure:

BookInventorySystem/
└── src/
    └── inventory_system/
        ├── controller/
        ├── model/
        ├── repository/
        └── service/


Open in VS Code: Open the main BookInventorySystem folder in Visual Studio Code.

Run Main Class: Open src/inventory_system/controller/MainApp.java. Above the main method, click the "Run" button provided by the Java extension.

Interact: The application will start in the integrated VS Code terminal, displaying the main menu. Follow the prompts to test the CRUD functionality (options 1 through 5).

Verify Persistence: Exit the application using Option 6. A file named book_inventory.dat will be created in the root directory. Run the app again, and it will load the previously saved data.

📝 .gitignore

The project includes a .gitignore file to ensure that only source code is tracked. It specifically ignores compiled files (.class), VS Code settings (.vscode/), and the persistent data file (book_inventory.dat).

Developed with: Pure Java (JDK) | Persistence: Java Serialization (Local File)