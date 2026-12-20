class LibraryItem {
    String title;
    int daysBorrowed;

    static int count = 0;

    // Default constructor
    LibraryItem() {
        title = "Unknown";
        daysBorrowed = 0;
        count++;
    }

    // Parameterized constructor
    LibraryItem(String title, int daysBorrowed) {
        this.title = title;
        this.daysBorrowed = daysBorrowed;
        count++;
    }

    // Copy constructor
    LibraryItem(LibraryItem item) {
        this.title = item.title;
        this.daysBorrowed = item.daysBorrowed;
        count++;
    }

    double calculateLateFee() {
        return 0;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Days Borrowed: " + daysBorrowed);
    }
}

// Book class
class Book extends LibraryItem {
    String author;
    int pages;

    // Default constructor
    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    // Parameterized constructor
    Book(String title, int days, String author, int pages) {
        super(title, days);
        this.author = author;
        this.pages = pages;
    }

    // Copy constructor
    Book(Book b) {
        super(b);
        author = b.author;
        pages = b.pages;
    }

    @Override
    double calculateLateFee() {
        return daysBorrowed * 2;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println("Late Fee: Rs." + calculateLateFee());
    }
}

// ReferenceBook class
class ReferenceBook extends Book {

    ReferenceBook(String title, int days, String author, int pages) {
        super(title, days, author, pages);
    }

    ReferenceBook(ReferenceBook r) {
        super(r);
    }

    @Override
    double calculateLateFee() {
        System.out.println("Reference books cannot be borrowed.");
        return 0;
    }
}

// Magazine class
class Magazine extends LibraryItem {
    int issueNumber;

    // Default constructor
    Magazine() {
        super();
        issueNumber = 0;
    }

    // Parameterized constructor
    Magazine(String title, int days, int issueNumber) {
        super(title, days);
        this.issueNumber = issueNumber;
    }

    // Copy constructor
    Magazine(Magazine m) {
        super(m);
        issueNumber = m.issueNumber;
    }

    @Override
    double calculateLateFee() {
        return daysBorrowed * 1;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Late Fee: Rs." + calculateLateFee());
    }
}

// Main class
public class Main3 {
    public static void main(String[] args) {

        Book b1 = new Book("Java Programming", 5, "James", 300);

        ReferenceBook r1 =
            new ReferenceBook("Data Structures", 0, "Mark", 500);

        Magazine m1 = new Magazine("Tech World", 3, 101);

        Book b2 = new Book();

        Book b3 = new Book(b1);

        Magazine m2 = new Magazine(m1);

        LibraryItem[] items = {b1, r1, m1, b2, b3, m2};

        for (LibraryItem item : items) {
            System.out.println("\n-------------------");
            item.display();
        }

        System.out.println("\nTotal Library Objects: " + LibraryItem.count);
    }
}
