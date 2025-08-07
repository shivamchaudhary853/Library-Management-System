import java.util.ArrayList;

class Book {
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void issue() {
        isIssued = true;
    }

    public void returnBook() {
        isIssued = false;
    }
}

class User {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void listBooks() {
        System.out.println("\nAvailable books:");
        for (Book book : books) {
            System.out.println("- " + book.getTitle() + " by " + book.getAuthor() +
                    (book.isIssued() ? " [Issued]" : " [Available]"));
        }
    }

    public void issueBook(String title, User user) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (!book.isIssued()) {
                    book.issue();
                    System.out.println(user.getName() + " issued the book: " + title);
                } else {
                    System.out.println("Book is already issued.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void returnBook(String title, User user) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (book.isIssued()) {
                    book.returnBook();
                    System.out.println(user.getName() + " returned the book: " + title);
                } else {
                    System.out.println("Book was not issued.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Library library = new Library();

        // Add some books
        library.addBook(new Book("Java Programming", "XYZ"));
        library.addBook(new Book("Effective Java", "Shivam"));
        library.addBook(new Book("Clean Code", "Elevated"));

        // Create a user
        User user1 = new User("Alice");

        // List books
        library.listBooks();

        // Issue a book
        library.issueBook("Effective Java", user1);

        // Try issuing the same book again
        library.issueBook("Effective Java", user1);

        // Return the book
        library.returnBook("Effective Java", user1);

        // List books after issue/return
        library.listBooks();
    }
}
