package File;

import Entity.*;
import java.io.*;
import java.util.*;

public class FileIO {
    public static void loadFromFile(Book[] books, Borrower[] borrowers, LoanRecord[] loans) {
        try {
            File bookFile = new File("./File/Books.txt");
            if (bookFile.exists()) {
                Scanner sc = new Scanner(bookFile);
                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (!line.isEmpty()) {
                        String data[] = line.split(";");
                        int index = Integer.parseInt(data[0]);
                        if (index >= 0 && index < books.length) {
                            books[index] = new Book(data[1], data[2], data[3]);
                            books[index].setAvailable(Boolean.parseBoolean(data[4]));
                        }
                    }
                }
                sc.close();
            }

            File borrowerFile = new File("./File/Borrowers.txt");
            if (borrowerFile.exists()) {
                Scanner sc = new Scanner(borrowerFile);
                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (!line.isEmpty()) {
                        String data[] = line.split(";");
                        int index = Integer.parseInt(data[0]);
                        if (index >= 0 && index < borrowers.length) {
                            borrowers[index] = new Borrower(data[1], data[2]);
                        }
                    }
                }
                sc.close();
            }

            File loanFile = new File("./File/LoanRecords.txt");
            if (loanFile.exists()) {
                Scanner sc = new Scanner(loanFile);
                while (sc.hasNextLine()) {
                    String line = sc.nextLine().trim();
                    if (!line.isEmpty()) {
                        String data[] = line.split(";");
                        int bookIndex = Integer.parseInt(data[0]);
                        int borrowerIndex = Integer.parseInt(data[1]);
                        String dueDate = data[2];
                        if (bookIndex >= 0 && bookIndex < books.length && borrowerIndex >= 0
                                && borrowerIndex < borrowers.length &&
                                books[bookIndex] != null && borrowers[borrowerIndex] != null) {
                            loans[bookIndex] = new LoanRecord(books[bookIndex], borrowers[borrowerIndex], dueDate);
                        }
                    }
                }
                sc.close();
            }
        } catch (Exception e) {
            System.out.println("Error loading from file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void saveChangesInFile(Book[] books, Borrower[] borrowers, LoanRecord[] loans) {
        try {
            FileWriter bookWriter = new FileWriter(new File("./File/Books.txt"));
            for (int i = 0; i < books.length; i++) {
                if (books[i] != null) {
                    bookWriter.write(i + ";" + books[i].getTitle() + ";" +
                            books[i].getAuthor() + ";" + books[i].getIsbn() + ";" +
                            books[i].isAvailable() + "\n");
                }
            }
            bookWriter.close();

            FileWriter borrowerWriter = new FileWriter(new File("./File/Borrowers.txt"));
            for (int i = 0; i < borrowers.length; i++) {
                if (borrowers[i] != null) {
                    borrowerWriter.write(i + ";" + borrowers[i].getName() + ";" +
                            borrowers[i].getId() + "\n");
                }
            }
            borrowerWriter.close();

            FileWriter loanWriter = new FileWriter(new File("./File/LoanRecords.txt"));
            for (int i = 0; i < loans.length; i++) {
                if (loans[i] != null) {
                    int borrowerIndex = findBorrowerIndex(borrowers, loans[i].getBorrower());
                    if (borrowerIndex != -1) {
                        loanWriter.write(i + ";" + borrowerIndex + ";" + loans[i].getDueDate() + "\n");
                    }
                }
            }
            loanWriter.close();

            System.out.println("Library data saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static int findBorrowerIndex(Borrower[] borrowers, Borrower borrower) {
        for (int i = 0; i < borrowers.length; i++) {
            if (borrowers[i] != null && borrowers[i].getId().equals(borrower.getId())) {
                return i;
            }
        }
        return -1;
    }

}
