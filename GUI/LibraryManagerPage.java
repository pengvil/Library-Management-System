package GUI;

import Entity.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import File.*;

public class LibraryManagerPage extends JFrame implements ActionListener {
    Font font16 = new Font("Console", Font.BOLD, 16);

    JLabel title, bookLabel, borrowerLabel, loanLabel, bookIdLabel, titleLabel, authorLabel, isbnLabel, borrowerIdLabel,
            nameLabel, idLabel,
            loanBookIdLabel, loanBorrowerIdLabel, dueDateLabel;

    JTextField bookIdTextField, titleTextField, authorTextField, isbnTextField, borrowerIdTextField, nameTextField,
            idTextField, loanBookIdTextField,
            loanBorrowerIdTextField, dueDateTextField;

    JButton addBookButton, removeBookButton, updateBookButton, bookClearButton, addBorrowerButton, updateBorrowerButton,
            removeBorrowerButton, borrowerClearButton,
            borrowButton, returnButton, loanClearButton, saveChangesButton;
    JTextArea screen;

    Book[] books = new Book[10];
    Borrower[] borrowers = new Borrower[10];
    LoanRecord[] loans = new LoanRecord[10];

    public LibraryManagerPage() {
        super("Library Manager");
        this.setSize(900, 650);
        this.setLocation(200, 50);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);

        this.setIconImage(new ImageIcon("./Images/library_icon.png").getImage());
        this.setLayout(null);

        FileIO.loadFromFile(books, borrowers, loans);

        title = new JLabel("Library Management System");
        title.setBounds(10, 10, 350, 30);
        title.setFont(new Font("Console", Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        this.add(title);

        ImageIcon titleIcon = new ImageIcon("./Images/library_icon.png");
        Image titleImg = titleIcon.getImage().getScaledInstance(64, 32, Image.SCALE_SMOOTH);
        JLabel titleImage = new JLabel(new ImageIcon(titleImg));
        titleImage.setBounds(370, 10, 64, 32);
        this.add(titleImage);

        bookLabel = new JLabel("Book Management");
        bookLabel.setBounds(10, 50, 200, 30);
        bookLabel.setFont(new Font("Console", Font.BOLD, 16));
        bookLabel.setForeground(Color.WHITE);
        this.add(bookLabel);

        ImageIcon bookIcon = new ImageIcon("./Images/book_icon.png");
        Image bookImg = bookIcon.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
        JLabel bookImage = new JLabel(new ImageIcon(bookImg));
        bookImage.setBounds(220, 53, 24, 24);
        this.add(bookImage);

        bookIdLabel = new JLabel("Book ID:");
        bookIdLabel.setBounds(10, 90, 150, 30);
        bookIdLabel.setFont(font16);
        bookIdLabel.setForeground(Color.WHITE);
        this.add(bookIdLabel);

        bookIdTextField = new JTextField("");
        bookIdTextField.setBounds(160, 90, 100, 30);
        bookIdTextField.setFont(font16);
        this.add(bookIdTextField);

        titleLabel = new JLabel("Title:");
        titleLabel.setBounds(10, 130, 150, 30);
        titleLabel.setFont(font16);
        titleLabel.setForeground(Color.WHITE);
        this.add(titleLabel);

        titleTextField = new JTextField("");
        titleTextField.setBounds(160, 130, 150, 30);
        titleTextField.setFont(font16);
        this.add(titleTextField);

        authorLabel = new JLabel("Author:");
        authorLabel.setBounds(10, 170, 150, 30);
        authorLabel.setFont(font16);
        authorLabel.setForeground(Color.WHITE);
        this.add(authorLabel);

        authorTextField = new JTextField("");
        authorTextField.setBounds(160, 170, 150, 30);
        authorTextField.setFont(font16);
        this.add(authorTextField);

        isbnLabel = new JLabel("ISBN:");
        isbnLabel.setBounds(10, 210, 150, 30);
        isbnLabel.setFont(font16);
        isbnLabel.setForeground(Color.WHITE);
        this.add(isbnLabel);

        isbnTextField = new JTextField("");
        isbnTextField.setBounds(160, 210, 150, 30);
        isbnTextField.setFont(font16);
        this.add(isbnTextField);

        addBookButton = new JButton("Add");
        addBookButton.setBounds(10, 250, 95, 30);
        addBookButton.setFont(font16);
        addBookButton.setBackground(Color.GREEN);
        addBookButton.setForeground(Color.WHITE);
        addBookButton.addActionListener(this);
        this.add(addBookButton);

        updateBookButton = new JButton("Update");
        updateBookButton.setBounds(120, 250, 95, 30);
        updateBookButton.setFont(font16);
        updateBookButton.setBackground(new Color(66, 179, 255));
        updateBookButton.setForeground(Color.WHITE);
        updateBookButton.addActionListener(this);
        this.add(updateBookButton);

        removeBookButton = new JButton("Remove");
        removeBookButton.setBounds(225, 250, 95, 30);
        removeBookButton.setFont(font16);
        removeBookButton.setBackground(Color.RED);
        removeBookButton.setForeground(Color.WHITE);
        removeBookButton.addActionListener(this);
        this.add(removeBookButton);

        bookClearButton = new JButton("Clear");
        bookClearButton.setBounds(270, 90, 50, 30);
        bookClearButton.setFont(font16);
        bookClearButton.addActionListener(this);
        this.add(bookClearButton);

        borrowerLabel = new JLabel("Borrower Management");
        borrowerLabel.setBounds(10, 300, 200, 30);
        borrowerLabel.setFont(new Font("Console", Font.BOLD, 16));
        borrowerLabel.setForeground(Color.WHITE);
        this.add(borrowerLabel);

        ImageIcon borrowerIcon = new ImageIcon("./Images/borrower_icon.png");
        Image borrowerImg = borrowerIcon.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
        JLabel borrowerImage = new JLabel(new ImageIcon(borrowerImg));
        borrowerImage.setBounds(220, 303, 24, 24);
        this.add(borrowerImage);

        borrowerIdLabel = new JLabel("Borrower ID:");
        borrowerIdLabel.setBounds(10, 340, 150, 30);
        borrowerIdLabel.setFont(font16);
        borrowerIdLabel.setForeground(Color.WHITE);
        this.add(borrowerIdLabel);

        borrowerIdTextField = new JTextField("");
        borrowerIdTextField.setBounds(160, 340, 100, 30);
        borrowerIdTextField.setFont(font16);
        this.add(borrowerIdTextField);

        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(10, 380, 150, 30);
        nameLabel.setFont(font16);
        nameLabel.setForeground(Color.WHITE);
        this.add(nameLabel);

        nameTextField = new JTextField("");
        nameTextField.setBounds(160, 380, 150, 30);
        nameTextField.setFont(font16);
        this.add(nameTextField);

        idLabel = new JLabel("ID Number:");
        idLabel.setBounds(10, 420, 150, 30);
        idLabel.setFont(font16);
        idLabel.setForeground(Color.WHITE);
        this.add(idLabel);

        idTextField = new JTextField("");
        idTextField.setBounds(160, 420, 150, 30);
        idTextField.setFont(font16);
        this.add(idTextField);

        addBorrowerButton = new JButton("Add");
        addBorrowerButton.setBounds(10, 460, 95, 30);
        addBorrowerButton.setFont(font16);
        addBorrowerButton.setBackground(Color.GREEN);
        addBorrowerButton.setForeground(Color.WHITE);
        addBorrowerButton.addActionListener(this);
        this.add(addBorrowerButton);

        updateBorrowerButton = new JButton("Update");
        updateBorrowerButton.setBounds(120, 460, 95, 30);
        updateBorrowerButton.setFont(font16);
        updateBorrowerButton.setBackground(new Color(66, 179, 255));
        updateBorrowerButton.setForeground(Color.WHITE);
        updateBorrowerButton.addActionListener(this);
        this.add(updateBorrowerButton);

        removeBorrowerButton = new JButton("Remove");
        removeBorrowerButton.setBounds(235, 460, 95, 30);
        removeBorrowerButton.setFont(font16);
        removeBorrowerButton.setBackground(Color.RED);
        removeBorrowerButton.setForeground(Color.WHITE);
        removeBorrowerButton.addActionListener(this);
        this.add(removeBorrowerButton);

        borrowerClearButton = new JButton("Clear");
        borrowerClearButton.setBounds(270, 340, 50, 30);
        borrowerClearButton.setFont(font16);
        borrowerClearButton.addActionListener(this);
        this.add(borrowerClearButton);

        loanLabel = new JLabel("Loan Management");
        loanLabel.setBounds(350, 50, 200, 30);
        loanLabel.setFont(new Font("Console", Font.BOLD, 16));
        loanLabel.setForeground(Color.WHITE);
        this.add(loanLabel);

        ImageIcon loanIcon = new ImageIcon("./Images/default_loan.png");
        Image loanImg = loanIcon.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
        JLabel loanImage = new JLabel(new ImageIcon(loanImg));
        loanImage.setBounds(550, 53, 24, 24);
        this.add(loanImage);

        loanBookIdLabel = new JLabel("Book ID:");
        loanBookIdLabel.setBounds(350, 90, 120, 30);
        loanBookIdLabel.setFont(font16);
        loanBookIdLabel.setForeground(Color.WHITE);
        this.add(loanBookIdLabel);

        loanBookIdTextField = new JTextField("");
        loanBookIdTextField.setBounds(470, 90, 100, 30);
        loanBookIdTextField.setFont(font16);
        this.add(loanBookIdTextField);

        loanBorrowerIdLabel = new JLabel("Borrower ID:");
        loanBorrowerIdLabel.setBounds(350, 130, 120, 30);
        loanBorrowerIdLabel.setFont(font16);
        loanBorrowerIdLabel.setForeground(Color.WHITE);
        this.add(loanBorrowerIdLabel);

        loanBorrowerIdTextField = new JTextField("");
        loanBorrowerIdTextField.setBounds(470, 130, 100, 30);
        loanBorrowerIdTextField.setFont(font16);
        this.add(loanBorrowerIdTextField);

        dueDateLabel = new JLabel("Due Date:");
        dueDateLabel.setBounds(350, 170, 120, 30);
        dueDateLabel.setFont(font16);
        dueDateLabel.setForeground(Color.WHITE);
        this.add(dueDateLabel);

        dueDateTextField = new JTextField("DD-MM-YYYY");
        dueDateTextField.setBounds(470, 170, 150, 30);
        dueDateTextField.setFont(font16);
        this.add(dueDateTextField);

        borrowButton = new JButton("Borrow");
        borrowButton.setBounds(350, 210, 130, 30);
        borrowButton.setFont(font16);
        borrowButton.setBackground(Color.BLUE);
        borrowButton.setForeground(Color.WHITE);
        borrowButton.addActionListener(this);
        this.add(borrowButton);

        returnButton = new JButton("Return");
        returnButton.setBounds(490, 210, 130, 30);
        returnButton.setFont(font16);
        returnButton.setBackground(Color.ORANGE);
        returnButton.setForeground(Color.WHITE);
        returnButton.addActionListener(this);
        this.add(returnButton);
        loanClearButton = new JButton("Clear");
        loanClearButton.setBounds(630, 90, 50, 30);
        loanClearButton.setFont(font16);
        loanClearButton.addActionListener(this);
        this.add(loanClearButton);

        saveChangesButton = new JButton("Save Changes");
        saveChangesButton.setBounds(350, 550, 300, 40);
        saveChangesButton.setFont(new Font("Console", Font.BOLD, 16));
        saveChangesButton.setBackground(Color.YELLOW);
        saveChangesButton.addActionListener(this);
        this.add(saveChangesButton);

        screen = new JTextArea();
        screen.setFont(new Font("Console", Font.BOLD, 12));
        screen.setEditable(false);
        screen.setBackground(Color.PINK);
        JScrollPane scrollPane = new JScrollPane(screen);
        scrollPane.setBounds(350, 250, 520, 290);
        this.add(scrollPane);

        ImageIcon bgIcon = new ImageIcon("./Images/bg_icon.jpeg");
        Image bgImg = bgIcon.getImage().getScaledInstance(900, 650, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(bgImg));
        background.setBounds(0, 0, 900, 650);
        this.add(background);

        updateScreen();
        this.setVisible(true);
    }

    public void updateScreen() {
        StringBuilder sb = new StringBuilder();
        sb.append(" ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ BOOKS ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ \n");
        for (int i = 0; i < books.length; i++) {
            if (books[i] != null) {
                sb.append(i + ". " + books[i] + "\n");
            }
        }

        sb.append("\n ~~~~~~~~~~~~~~~~~~~~~~~~~~~~ BORROWERS ~~~~~~~~~~~~~~~~~~~~~~~~~~~~ \n");
        for (int i = 0; i < borrowers.length; i++) {
            if (borrowers[i] != null) {
                sb.append(i + ". " + borrowers[i] + "\n");
            }
        }

        sb.append("\n ~~~~~~~~~~~~~~~~~~~~~~~~~~ CURRENT LOANS ~~~~~~~~~~~~~~~~~~~~~~~~~~ \n");
        for (int i = 0; i < loans.length; i++) {
            if (loans[i] != null) {
                sb.append("Book [" + i + "]: " + loans[i] + "\n");
            }
        }

        screen.setText(sb.toString());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBookButton) {
            String title = titleTextField.getText().trim();
            String author = authorTextField.getText().trim();
            String isbn = isbnTextField.getText().trim();

            if (title.isEmpty() || author.isEmpty() || isbn.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all book fields!");
                return;
            }

            for (int i = 0; i < books.length; i++) {
                if (books[i] == null) {
                    books[i] = new Book(title, author, isbn);
                    JOptionPane.showMessageDialog(this, "Book added successfully at ID: " + i);
                    bookIdTextField.setText("");
                    titleTextField.setText("");
                    authorTextField.setText("");
                    isbnTextField.setText("");
                    updateScreen();
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Book storage is full!");
        }

        else if (e.getSource() == updateBookButton) {
            String bookIdStr = bookIdTextField.getText().trim();
            if (bookIdStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Book ID to update!");
                return;
            }

            int bookId = Integer.parseInt(bookIdStr);
            if (bookId < 0 || bookId >= books.length || books[bookId] == null) {
                JOptionPane.showMessageDialog(this, "Invalid Book ID!");
                return;
            }

            String title = titleTextField.getText().trim();
            String author = authorTextField.getText().trim();
            String isbn = isbnTextField.getText().trim();

            if (!title.isEmpty() && !author.isEmpty() && !isbn.isEmpty()) {
                boolean wasAvailable = books[bookId].isAvailable();
                books[bookId] = new Book(title, author, isbn);
                books[bookId].setAvailable(wasAvailable);
                JOptionPane.showMessageDialog(this, "Book updated successfully!");
                bookIdTextField.setText("");
                titleTextField.setText("");
                authorTextField.setText("");
                isbnTextField.setText("");
                updateScreen();
            }
        }

        else if (e.getSource() == removeBookButton) {
            String bookIdStr = bookIdTextField.getText().trim();
            if (bookIdStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Book ID to remove!");
                return;
            }

            int bookId = Integer.parseInt(bookIdStr);
            if (bookId < 0 || bookId >= books.length || books[bookId] == null) {
                JOptionPane.showMessageDialog(this, "Invalid Book ID!");
                return;
            }

            if (loans[bookId] != null) {
                JOptionPane.showMessageDialog(this, "Cannot remove book - it's currently loaned!");
                return;
            }

            books[bookId] = null;
            JOptionPane.showMessageDialog(this, "Book removed successfully!");
            bookIdTextField.setText("");
            updateScreen();
        }

        else if (e.getSource() == bookClearButton) {
            bookIdTextField.setText("");
            titleTextField.setText("");
            authorTextField.setText("");
            isbnTextField.setText("");
        }

        else if (e.getSource() == addBorrowerButton) {
            String name = nameTextField.getText().trim();
            String id = idTextField.getText().trim();

            if (name.isEmpty() || id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all borrower fields!");
                return;
            }

            for (int i = 0; i < borrowers.length; i++) {
                if (borrowers[i] == null) {
                    borrowers[i] = new Borrower(name, id);
                    JOptionPane.showMessageDialog(this, "Borrower added successfully at ID: " + i);
                    nameTextField.setText("");
                    idTextField.setText("");
                    updateScreen();
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Borrower storage is full!");
        }

        else if (e.getSource() == updateBorrowerButton) {
            String borrowerIdStr = borrowerIdTextField.getText().trim();
            if (borrowerIdStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Borrower ID to update!");
                return;
            }

            int borrowerId = Integer.parseInt(borrowerIdStr);
            if (borrowerId < 0 || borrowerId >= borrowers.length || borrowers[borrowerId] == null) {
                JOptionPane.showMessageDialog(this, "Invalid Borrower ID!");
                return;
            }

            String name = nameTextField.getText().trim();
            String id = idTextField.getText().trim();

            if (!name.isEmpty() && !id.isEmpty()) {
                borrowers[borrowerId] = new Borrower(name, id);
                JOptionPane.showMessageDialog(this, "Borrower updated successfully!");
                borrowerIdTextField.setText("");
                nameTextField.setText("");
                idTextField.setText("");
                updateScreen();
            }
        }

        else if (e.getSource() == removeBorrowerButton) {
            String borrowerIdStr = borrowerIdTextField.getText().trim();
            if (borrowerIdStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Borrower ID to remove!");
                return;
            }

            int borrowerId = Integer.parseInt(borrowerIdStr);
            if (borrowerId < 0 || borrowerId >= borrowers.length || borrowers[borrowerId] == null) {
                JOptionPane.showMessageDialog(this, "Invalid Borrower ID!");
                return;
            }

            boolean hasActiveLoans = false;
            for (int i = 0; i < loans.length; i++) {
                if (loans[i] != null && loans[i].getBorrower().getId().equals(borrowers[borrowerId].getId())) {
                    hasActiveLoans = true;
                    break;
                }
            }

            if (hasActiveLoans) {
                JOptionPane.showMessageDialog(this, "Cannot remove borrower - they have active loans!");
                return;
            }

            borrowers[borrowerId] = null;
            JOptionPane.showMessageDialog(this, "Borrower removed successfully!");
            borrowerIdTextField.setText("");
            updateScreen();
        }

        else if (e.getSource() == borrowerClearButton) {
            borrowerIdTextField.setText("");
            nameTextField.setText("");
            idTextField.setText("");
        }

        else if (e.getSource() == borrowButton) {
            String bookIdStr = loanBookIdTextField.getText().trim();
            String borrowerIdStr = loanBorrowerIdTextField.getText().trim();
            String dueDate = dueDateTextField.getText().trim();

            if (bookIdStr.isEmpty() || borrowerIdStr.isEmpty() || dueDate.isEmpty() || dueDate.equals("DD-MM-YYYY")) {
                JOptionPane.showMessageDialog(this, "Please fill all loan fields!");
                return;
            }

            int bookId = Integer.parseInt(bookIdStr);
            int borrowerId = Integer.parseInt(borrowerIdStr);

            if (bookId < 0 || bookId >= books.length || books[bookId] == null) {
                JOptionPane.showMessageDialog(this, "Invalid Book ID!");
                return;
            }

            if (borrowerId < 0 || borrowerId >= borrowers.length || borrowers[borrowerId] == null) {
                JOptionPane.showMessageDialog(this, "Invalid Borrower ID!");
                return;
            }

            if (!books[bookId].isAvailable()) {
                JOptionPane.showMessageDialog(this, "Book is not available for borrowing!");
                return;
            }

            if (loans[bookId] != null) {
                JOptionPane.showMessageDialog(this, "Book is already loaned out!");
                return;
            }

            books[bookId].setAvailable(false);
            loans[bookId] = new LoanRecord(books[bookId], borrowers[borrowerId], dueDate);
            JOptionPane.showMessageDialog(this, "Book borrowed successfully!");
            loanBookIdTextField.setText("");
            loanBorrowerIdTextField.setText("");
            dueDateTextField.setText("DD-MM-YYYY");
            updateScreen();
        }

        else if (e.getSource() == returnButton) {
            String bookIdStr = loanBookIdTextField.getText().trim();
            if (bookIdStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Book ID to return!");
                return;
            }

            int bookId = Integer.parseInt(bookIdStr);
            if (bookId < 0 || bookId >= books.length || books[bookId] == null) {
                JOptionPane.showMessageDialog(this, "Invalid Book ID!");
                return;
            }

            if (loans[bookId] == null) {
                JOptionPane.showMessageDialog(this, "This book is not currently loaned out!");
                return;
            }

            books[bookId].setAvailable(true);
            loans[bookId] = null;
            JOptionPane.showMessageDialog(this, "Book returned successfully!");
            loanBookIdTextField.setText("");
            updateScreen();
        }

        else if (e.getSource() == loanClearButton) {
            loanBookIdTextField.setText("");
            loanBorrowerIdTextField.setText("");
            dueDateTextField.setText("DD-MM-YYYY");
        }

        else if (e.getSource() == saveChangesButton) {
            FileIO.saveChangesInFile(books, borrowers, loans);
            JOptionPane.showMessageDialog(this, "All changes saved successfully!");
        }
    }
}