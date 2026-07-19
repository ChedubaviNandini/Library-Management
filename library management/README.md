# Library Management System

A comprehensive Java console application for managing library operations including book management, member management, and circulation tracking. Built with Maven and demonstrating advanced Object-Oriented Programming principles.

## Project Overview

The Library Management System is a professional console-based application built using Object-Oriented Programming principles in Java 17 with Maven build tool. It provides a complete solution for managing books, members, and library operations such as issuing and returning books. The system demonstrates all major OOP concepts including encapsulation, inheritance, polymorphism, abstraction, interfaces, constructors, method overloading, method overriding, packages, access modifiers, static members, final keyword, and exception handling.

## Features

### Book Management
- Add new books with comprehensive validation
- Display all books in formatted tables using printf()
- Search books by ID, title, or author
- Update book details with partial updates
- Remove books from library
- Track available and issued quantities
- ISBN support with validation

### Member Management
- Add new members with validation
- Display all members in formatted tables
- Search members by ID
- Remove members from library
- Support for regular members and librarians
- Membership type tracking (Regular, Premium)
- Track issued books per member

### Circulation Management
- Issue books to members
- Return books to library
- Automatic availability tracking
- Prevent issuing unavailable books
- Track member borrowing history

### Data Persistence
- Automatic data loading on startup
- Automatic data saving after modifications
- File-based storage (books.txt, members.txt)
- Repository pattern for data access
- CSV format for easy data management

### Input Validation
- Book ID validation (alphanumeric)
- Member ID validation (alphanumeric)
- ISBN validation
- Price validation (positive numbers)
- Quantity validation (non-negative)
- Phone number validation (10 digits)
- Email validation (proper format)
- Menu selection validation
- Duplicate ID prevention

### Reporting
- Generate comprehensive library reports
- Total books count
- Available books count
- Issued books count
- Total members count
- Books by category breakdown

### Exception Handling
- InputMismatchException handling
- IOException handling
- FileNotFoundException handling
- NullPointerException handling
- IllegalArgumentException handling
- Duplicate ID handling
- Book not found handling
- Member not found handling
- Book unavailable handling

## Technologies Used

- **Java 17** - Programming language
- **Maven** - Build tool and dependency management
- **Java I/O** - File handling (BufferedReader, PrintWriter, FileReader, FileWriter)
- **Java Collections Framework** - ArrayList for data storage
- **Java Util** - Pattern for regex validation
- **Object-Oriented Programming** - Encapsulation, inheritance, polymorphism, abstraction

## Project Structure

```
LibraryManagementSystem/
│
├── pom.xml                          - Maven configuration file
├── README.md                        - Project documentation
├── books.txt                        - File storage for books
├── members.txt                      - File storage for members
│
└── src/
    └── main/
        └── java/
            └── com/
                └── library/
                    ├── model/
                    │      Manageable.java        - Interface for CRUD operations
                    │      Person.java            - Abstract base class for persons
                    │      Book.java              - Book model class
                    │      Member.java            - Member model class
                    │      Librarian.java         - Librarian model class
                    │
                    ├── service/
                    │      LibraryService.java    - Main service implementing Manageable
                    │
                    ├── repository/
                    │      BookRepository.java    - Book data access layer
                    │      MemberRepository.java  - Member data access layer
                    │
                    ├── util/
                    │      FileManager.java       - File handling utilities
                    │      InputValidator.java    - Input validation utilities
                    │      ConsoleHelper.java     - Console I/O utilities
                    │
                    └── main/
                           Main.java              - Application entry point
```

## OOP Concepts Demonstrated

### 1. Encapsulation
- All fields in classes are private
- Public getters and setters provide controlled access
- Data hiding protects internal state
- Repository pattern encapsulates data access

### 2. Inheritance
- `Member` class extends `Person` abstract class
- `Librarian` class extends `Person` abstract class
- Inherits all properties and methods from parent class
- Adds additional fields specific to each type

### 3. Polymorphism
- Method overriding: `displayDetails()` in Member and Librarian
- Method overloading: Multiple constructors in Book, Member, Librarian
- Interface implementation: LibraryService implements Manageable
- Dynamic method dispatch through inheritance

### 4. Abstraction
- `Person` is an abstract class with abstract method `displayDetails()`
- `Manageable` interface defines contract for CRUD operations
- Classes abstract real-world entities (Book, Member, Librarian)
- Hide implementation details, expose only necessary functionality

### 5. Interfaces
- `Manageable` interface defines CRUD operations
- `LibraryService` implements `Manageable` interface
- Demonstrates interface-based design
- Enables polymorphic behavior

### 6. Constructors
- Default constructors in all classes
- Parameterized constructors for initialization
- Constructor chaining in inheritance
- Method overloading with constructors

### 7. Method Overloading
- Multiple constructors with different parameters
- `toString()` and `fromString()` methods for file handling
- Various search methods with different parameters

### 8. Method Overriding
- `displayDetails()` overridden in Member and Librarian
- `toString()` overridden in all model classes
- Interface methods implemented in LibraryService

### 9. Packages
- Organized into logical packages: model, service, repository, util, main
- Proper package declarations in all classes
- Maven standard directory structure
- Clean separation of concerns

### 10. Access Modifiers
- Private fields for encapsulation
- Public methods for external access
- Protected methods where needed
- Package-private for internal use

### 11. Static Members
- Static validation methods in InputValidator
- Static file methods in FileManager
- Static counter in Member (totalMembers)
- Static counter in Librarian (totalLibrarians)

### 12. Final Keyword
- `isbn` field in Book is final (cannot be changed)
- Ensures data integrity for critical fields
- Demonstrates proper use of final

### 13. Exception Handling
- Try-catch blocks for file operations
- Custom exception for duplicate IDs
- Input validation prevents runtime exceptions
- Graceful error handling for invalid inputs
- Multiple exception types handled

### 14. ArrayList
- Used for dynamic book and member storage
- Provides flexible collection operations
- Demonstrates Collections framework usage

### 15. File Handling
- BufferedReader and FileReader for reading files
- PrintWriter and FileWriter for writing files
- Automatic data persistence
- Repository pattern for file operations

### 16. Scanner Class
- Encapsulated in ConsoleHelper utility
- Demonstrates user interaction
- Proper resource management

## Compilation Instructions

### Using Maven (Recommended)

```bash
# Navigate to project directory
cd "c:/Users/Chedu/OneDrive/Desktop/library management"

# Clean and compile
mvn clean compile

# Package into JAR
mvn package

# Run the application
mvn exec:java -Dexec.mainClass="com.library.main.Main"

# Or run the JAR directly
java -jar target/LibraryManagementSystem-1.0-SNAPSHOT.jar
```

### Using Command Line (Without Maven)

```bash
# Navigate to src directory
cd "c:/Users/Chedu/OneDrive/Desktop/library management/src/main/java"

# Compile all Java files
javac -d . com/library/model/*.java com/library/util/*.java com/library/repository/*.java com/library/service/*.java com/library/main/*.java

# Run the application
java com.library.main.Main
```

### Using IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA
2. IDE will automatically detect Maven project
3. Wait for Maven import to complete
4. Right-click on `Main.java`
5. Select "Run 'Main.main()'"
6. Or press Shift+F10

### Using Eclipse

1. Import as "Existing Maven Project"
2. Select the project directory
3. Eclipse will automatically configure the project
4. Right-click on `Main.java`
5. Select "Run As > Java Application"

### Using VS Code

1. Install "Extension Pack for Java" extension
2. Open the project folder in VS Code
3. VS Code will detect Maven project
4. Press F5 to run or click "Run" button
5. Or use terminal: `mvn exec:java`

## Running Instructions

### Maven Command Line
```bash
mvn exec:java -Dexec.mainClass="com.library.main.Main"
```

### Direct JAR Execution
```bash
java -jar target/LibraryManagementSystem-1.0-SNAPSHOT.jar
```

### IDE Execution
Follow the IDE-specific instructions above.

## Sample Output

```
==============================================
    LIBRARY MANAGEMENT SYSTEM
==============================================

==============================================
              MAIN MENU
==============================================
1.  Add Book
2.  Display Books
3.  Search Book
4.  Update Book
5.  Remove Book
6.  Add Member
7.  Display Members
8.  Search Member
9.  Issue Book
10. Return Book
11. Generate Report
12. Save Data
13. Exit
==============================================
Enter your choice: 1

==============================================
    ADD NEW BOOK
==============================================
Enter Book ID: BK006
Enter Title: Spring in Action
Enter Author: Craig Walls
Enter Category: Programming
Enter Publisher: Manning
Enter ISBN: 978-1617294945
Enter Price: 49.99
Enter Quantity: 3
Book added successfully!
Books saved successfully!

Press Enter to continue...
```

```
==============================================
    ALL BOOKS
==============================================
Book ID     Title                           Author               Category        Publisher              ISBN             Price     Qty     Avail   
============================================================================================================================================
BK001       Java Programming                James Gosling        Programming     Oracle Press           978-0134685991   49.99     5       5       
BK002       Clean Code                      Robert Martin        Programming     Prentice Hall          978-0132350884   35.50     3       2       
BK003       Effective Java                  Joshua Bloch         Programming     Addison-Wesley         978-0134685997   45.00     4       4       
Total Books: 3
```

```
==============================================
    LIBRARY REPORT
==============================================
----------------------------------------
Total Books                       : 3
Available Books                   : 11
Issued Books                      : 1
Total Members                     : 3
----------------------------------------

Books by Category:
Programming                       : 3
----------------------------------------
```

## Menu Options

1. **Add Book** - Add a new book to the library with validation
2. **Display Books** - View all books in a formatted table
3. **Search Book** - Search books by ID, title, or author
4. **Update Book** - Update existing book details
5. **Remove Book** - Remove a book from the library
6. **Add Member** - Add a new member with validation
7. **Display Members** - View all members in a formatted table
8. **Search Member** - Search members by ID
9. **Issue Book** - Issue a book to a member
10. **Return Book** - Return a book to the library
11. **Generate Report** - Generate a comprehensive library report
12. **Save Data** - Manually save all data to files
13. **Exit** - Exit the application (data is auto-saved)

## File Storage

The system automatically creates and manages two files:

- **books.txt** - Stores all book information in CSV format
  - Format: `bookId,title,author,category,publisher,isbn,price,quantity,availableQuantity`
  
- **members.txt** - Stores all member information in CSV format
  - Format: `memberId,name,phone,email,membershipType,issuedBooks,MEMBER` (for members)
  - Format: `employeeId,name,phone,email,designation,LIBRARIAN` (for librarians)

## Input Validation Rules

- **Book ID**: Alphanumeric characters only, no spaces or special characters
- **Member ID**: Alphanumeric characters only, no spaces or special characters
- **ISBN**: Must be valid ISBN-10 or ISBN-13 format
- **Price**: Must be a positive number
- **Quantity**: Must be a non-negative integer
- **Phone Number**: Must be exactly 10 digits
- **Email**: Must follow standard email format (user@domain.com)
- **Menu Choice**: Must be between 1 and 13
- **Duplicate IDs**: System prevents duplicate book and member IDs

## Error Handling

The system handles various error scenarios:

- `InputMismatchException` - Invalid numeric inputs
- `IOException` - File operation errors
- `FileNotFoundException` - Missing data files on startup
- `NullPointerException` - Null reference errors
- `IllegalArgumentException` - Invalid argument errors
- `DuplicateIdException` - Duplicate ID attempts
- Book not found errors
- Member not found errors
- Book unavailable for issue
- Empty or null input fields

## Code Quality

- Clean, professional Java code following naming conventions
- Comprehensive JavaDoc comments on every class and method
- Proper package organization following Maven standards
- No duplicate code (DRY principle)
- Consistent formatting and indentation
- Meaningful variable and method names
- Proper exception handling throughout
- Design patterns implemented (Repository, Service, Interface)

## Requirements

- Java Development Kit (JDK) 17 or higher
- Apache Maven 3.6 or higher (for Maven build)
- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code) or command line
- Text editor for viewing files

## Future Enhancements

Potential improvements for future versions:

- Graphical User Interface (GUI) using JavaFX or Swing
- Database integration (JDBC with MySQL/PostgreSQL)
- Book reservation system
- Fine calculation for late returns
- Member categories with different borrowing limits
- Barcode/QR code scanning
- Email notifications for due dates
- Advanced search with filters
- Export reports to PDF/Excel
- Multi-user support with authentication
- Transaction history tracking
- REST API for web integration
- Unit testing with JUnit
- Integration testing
- Logging framework integration
- Configuration management
- Internationalization (i18n) support

## License

This project is created for educational purposes to demonstrate Object-Oriented Programming concepts in Java.

## Author

Library Management System - A comprehensive Maven-based Java console application demonstrating advanced OOP principles and design patterns.
