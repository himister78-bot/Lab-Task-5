import java.util.*;

class Book {
    private String title;
    private String author;
    private String ISBN;
    private String category;
    private boolean isAvailable;

    public Book(String title, String author, String ISBN, String category) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.category = category;
        this.isAvailable = true;
    }

    public void getDetails() {
        System.out.println("Title: " + title + ", Author: " + author + 
                           ", ISBN: " + ISBN + ", Category: " + category +
                           ", Available: " + isAvailable);
    }

    public void setAvailability(boolean status) {
        this.isAvailable = status;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getTitle() {
        return title;
    }
}

abstract class Member {
    protected int memberID;
    protected String name;
    protected String address;
    protected String phone;
    protected List<Book> borrowedBooks = new ArrayList<>();

    public Member(int memberID, String name, String address, String phone) {
        this.memberID = memberID;
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    public void borrowBook(Book book) {
        if (book.isAvailable() && canBorrowMoreBooks()) {
            borrowedBooks.add(book);
            book.setAvailability(false);
            System.out.println(name + " borrowed " + book.getTitle());
        } else {
            System.out.println("Cannot borrow " + book.getTitle());
        }
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
        book.setAvailability(true);
        System.out.println(name + " returned " + book.getTitle());
    }

    protected abstract boolean canBorrowMoreBooks();
}

class Student extends Member {
    private int borrowingLimit = 3;

    public Student(int memberID, String name, String address, String phone) {
        super(memberID, name, address, phone);
    }

    @Override
    protected boolean canBorrowMoreBooks() {
        return borrowedBooks.size() < borrowingLimit;
    }
}

class Teacher extends Member {
    private int borrowingLimit = 5;

    public Teacher(int memberID, String name, String address, String phone) {
        super(memberID, name, address, phone);
    }

    @Override
    protected boolean canBorrowMoreBooks() {
        return borrowedBooks.size() < borrowingLimit;
    }
}

class Librarian {
    private int employeeID;
    private String name;

    public Librarian(int employeeID, String name) {
        this.employeeID = employeeID;
        this.name = name;
    }

    public void issueBook(Member member, Book book) {
        member.borrowBook(book);
    }

    public void collectBook(Member member, Book book) {
        member.returnBook(book);
    }

    public void updateBookRecord(Book book) {
        System.out.println("Updating record for " + book.getTitle());
    }
}

class Library {
    private String name;
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<Librarian> librarians = new ArrayList<>();

    public Library(String name) {
        this.name = name;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public void hireLibrarian(Librarian librarian) {
        librarians.add(librarian);
    }

    public void displayBooks() {
        for (Book b : books) {
            b.getDetails();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Library library = new Library("City Library");

        Book b1 = new Book("AI Basics", "John Smith", "1234", "Technology");
        Book b2 = new Book("History of Europe", "Anna Brown", "5678", "History");
        library.addBook(b1);
        library.addBook(b2);

        Student s1 = new Student(1, "Ali", "Street 12", "0300-1234567");
        Teacher t1 = new Teacher(2, "Mr. Khan", "Street 34", "0300-7654321");
        library.registerMember(s1);
        library.registerMember(t1);

        Librarian l1 = new Librarian(100, "Sara");
        library.hireLibrarian(l1);

        l1.issueBook(s1, b1);
        l1.collectBook(s1, b1);

        library.displayBooks();
    }
}