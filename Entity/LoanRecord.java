package Entity;

public class LoanRecord {
    private Book book;
    private Borrower borrower;
    private String dueDate;
    
    public LoanRecord(Book book, Borrower borrower, String dueDate) {
        this.book = book;
        this.borrower = borrower;
        this.dueDate = dueDate;
    }
    
    public Book getBook() { return book; }
    public Borrower getBorrower() { return borrower; }
    public String getDueDate() { return dueDate; }
    
    @Override
    public String toString() {
        return "Book: " + book.getTitle() + ", Borrower: " + borrower.getName() + 
               ", Due Date: " + dueDate;
    }
}
