
import java.util.ArrayList;

class LibraryItem {

    int id;
    String title;
    int year;

    static int count = 0;

    // 1. Parameterized constructor
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    // 2. Default constructor
    LibraryItem() {
        this(0, "Unknown", 0);
    }

    // 3. Copy constructor
    LibraryItem(LibraryItem obj) {
        this(obj.id, obj.title, obj.year);
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

// Book inherits LibraryItem
class Book extends LibraryItem {

    String author;
    int pages;

    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    // Placeholder constructor
    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    // Copy constructor
    Book(Book obj) {
        super(obj);
        author = obj.author;
        pages = obj.pages;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    @Override
    double lateFee(int days) {
        return days * 2;
    }
}

// ReferenceBook inherits Book
class ReferenceBook extends Book {

    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {

        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    ReferenceBook() {
        super();
        edition = 1;
        isRestricted = true;
    }

    ReferenceBook(ReferenceBook obj) {
        super(obj);
        edition = obj.edition;
        isRestricted = obj.isRestricted;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    @Override
    double lateFee(int days) {
        return -1;
    }
}

// Magazine inherits LibraryItem
class Magazine extends LibraryItem {

    int issueNumber;
    String publisher;

    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {

        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    Magazine() {
        super();
        issueNumber = 0;
        publisher = "Unknown";
    }

    Magazine(Magazine obj) {
        super(obj);
        issueNumber = obj.issueNumber;
        publisher = obj.publisher;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    @Override
    double lateFee(int days) {
        return days * 1;
    }
}

public class Main10 {

    public static void main(String[] args) {

        ArrayList<LibraryItem> items = new ArrayList<>();

        // Full details
        Book b1 = new Book(
            101, "Java Programming", 2024,
            "James", 500
        );

        Magazine m1 = new Magazine(
            102, "Science Today", 2025,
            25, "ABC Publications"
        );

        ReferenceBook r1 = new ReferenceBook(
            103, "Computer Science Encyclopedia", 2023,
            "John", 800, 3, true
        );

        // Placeholder
        Book b2 = new Book();

        // Duplicate existing records
        Book b3 = new Book(b1);
        Magazine m2 = new Magazine(m1);

        // Add all objects to mixed list
        items.add(b1);
        items.add(m1);
        items.add(r1);
        items.add(b2);
        items.add(b3);
        items.add(m2);

        // Display details and late fees
        for (LibraryItem item : items) {

            System.out.println("\n--------------------");

            item.display();

            double fee = item.lateFee(5);

            if (fee == -1) {
                System.out.println("Cannot be borrowed");
                System.out.println("Late Fee: Not Applicable");
            } else {
                System.out.println("Late Fee: Rs." + fee);
            }
        }

        System.out.println("\nTotal Items Created: " + LibraryItem.count);
    }
}
