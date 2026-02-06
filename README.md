# Library Management System

A Java Swing-based desktop application for managing library operations including books, borrowers, and loan records.

## Features

- **Book Management**
  - Add, update, and remove books
  - Track book availability status
  - Store book details (title, author, ISBN)

- **Borrower Management**
  - Add, update, and remove borrowers
  - Store borrower information (name, ID)
  - Prevent removal of borrowers with active loans

- **Loan Management**
  - Issue books to borrowers
  - Track due dates
  - Return books
  - Automatic availability updates

- **Data Persistence**
  - Save and load data from text files
  - Automatic data validation
  - Error handling for file operations

## Screenshots

The application features a user-friendly GUI with:
- Book management panel
- Borrower management panel
- Loan management panel
- Real-time data display area

## Project Structure

```
Library-Management-System/
├── Entity/
│   ├── Book.java           # Book entity class
│   ├── Borrower.java       # Borrower entity class
│   └── LoanRecord.java     # Loan record entity class
├── File/
│   ├── FileIO.java         # File input/output operations
│   ├── Books.txt           # Book data storage
│   ├── Borrowers.txt       # Borrower data storage
│   └── LoanRecords.txt     # Loan records storage
├── GUI/
│   └── LibraryManagerPage.java  # Main GUI interface
├── Images/
│   ├── library_icon.png
│   ├── book_icon.png
│   ├── borrower_icon.png
│   ├── default_loan.png
│   └── bg_icon.jpeg
└── Start.java              # Main entry point
```

## Requirements

- Java Development Kit (JDK) 8 or higher
- Java Swing library (included in JDK)

## Installation & Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/yourusername/Library-Management-System.git
   cd Library-Management-System
   ```

2. Compile the Java files:
   ```bash
   javac Start.java
   ```

3. Run the application:
   ```bash
   java Start
   ```

## Usage

### Adding a Book
1. Enter book details in the Book Management section
2. Click "Add" button
3. Note the assigned Book ID for future reference

### Adding a Borrower
1. Enter borrower details in the Borrower Management section
2. Click "Add" button
3. Note the assigned Borrower ID

### Borrowing a Book
1. Enter Book ID and Borrower ID in the Loan Management section
2. Enter due date in DD-MM-YYYY format
3. Click "Borrow" button

### Returning a Book
1. Enter the Book ID in the Loan Management section
2. Click "Return" button

### Saving Changes
- Click "Save Changes" button to persist all data to files

## Data Storage

The application stores data in three text files:
- `Books.txt` - Book information
- `Borrowers.txt` - Borrower information
- `LoanRecords.txt` - Active loan records

Data format uses semicolon (;) as delimiter.

## Future Enhancements

- Search functionality for books and borrowers
- Late fee calculation
- Borrowing history
- Database integration
- Report generation
- User authentication

## License

This project is open source and available under the MIT License.

## Author

Created as a Java Swing project for library management operations.

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.
