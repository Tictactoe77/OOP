import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // PART 2: Using default constructor and setting values manually
        Book book1 = new Book();
        book1.title = "Atomic Habits";
        book1.author = "James Clear";
        book1.isbn = "9780735211292";
        book1.publicationDate = LocalDate.of(2018, 10, 16);

        Book book2 = new Book();
        book2.title = "The Alchemist";
        book2.author = "Paulo Coelho";
        book2.isbn = "9780061122415";
        book2.publicationDate = LocalDate.of(1988, 4, 15);

        book1.printBookInfo();
        book2.printBookInfo();


        // PART 3: Using parameterized constructor
        Book book3 = new Book(
                "Rich Dad Poor Dad",
                "Robert Kiyosaki",
                "9781612680194",
                LocalDate.of(1997, 4, 1)
        );

        Book book4 = new Book(
                "Harry Potter and the Sorcerer's Stone",
                "J.K. Rowling",
                "9780590353427",
                LocalDate.of(1997, 6, 26)
        );

        book3.printBookInfo();
        book4.printBookInfo();
    }
}