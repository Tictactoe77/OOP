import java.time.LocalDate;

public class Book {

    String title;
    String author;
    String isbn;
    LocalDate publicationDate;

    // Parameterized Constructor (Part 3)
    public Book(String title, String author, String isbn, LocalDate publicationDate) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationDate = publicationDate;
    }

    // Default Constructor (needed for Part 2 manual setting)
    public Book() {
    }

    // Method to print book information
    public void printBookInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Publication Date: " + publicationDate);
        System.out.println("----------------------------");
    }
}