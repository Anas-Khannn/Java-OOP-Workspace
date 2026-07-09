import java.util.ArrayList;
import java.util.Scanner;


// class with its members
class Book {

    // Private members
    private int bookId;
    private String title;
    private String author;
    private boolean isIssued;
    private int dueDays;

    // Constructor
    public Book(int bookId, String title, String author)
    {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false;
        this.dueDays = 0;
    }

    // Getters and setters
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public int getDueDays() {
        return dueDays;
    }

    public void setIssued(boolean issued) {
        this.isIssued = issued;
    }

    public void setDueDays(int days) {
        this.dueDays = days;
    }
      // Display function
    public void displayBook() {
        System.out.println("ID: " + bookId +
                " | Title: " + title +
                " | Author: " + author +
                " | Issued: " + isIssued +
                " | Due Days: " + dueDays);
    }
}

// Member class
class Member {

    // Member class attributes
    private int memberId;
    private String name;
    private ArrayList<Book> issuedBooks;


     // Member class Constructor
    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        issuedBooks = new ArrayList<>();
    }

    // Getters and setters
    public int getMemberId() {
        return memberId;
    }

    public void issueBook(Book book) {
        issuedBooks.add(book);
    }

    public void returnBook(Book book) {
        issuedBooks.remove(book);
    }

    public void displayMember() {

        System.out.println("Member ID: " + memberId + " | Name: " + name);

        if (issuedBooks.isEmpty()) {
            System.out.println("No books issued.");
        } else {
            System.out.println("Issued Books:");
            for (Book b : issuedBooks) {
                System.out.println("- " + b.getTitle());
            }
        }
    }
}


// Library Class
class Library {

    // Arrays of book list
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    private final int LATE_FEE_PER_DAY = 5; // fine per day


    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member added successfully.");
    }


    // ISSUE BOOK (WITH DUE DATE)
    public void issueBook(int bookId, int memberId, int dueDays) {

        Book selectedBook = null;
        Member selectedMember = null;

        for (Book b : books) {
            if (b.getBookId() == bookId) {
                selectedBook = b;
            }
        }

        for (Member m : members) {
            if (m.getMemberId() == memberId) {
                selectedMember = m;
            }
        }

        if (selectedBook == null || selectedMember == null) {
            System.out.println("Invalid book or member ID.");
            return;
        }

        if (selectedBook.isIssued()) {
            System.out.println("Book already issued!");
        } else {
            selectedBook.setIssued(true);
            selectedBook.setDueDays(dueDays);
            selectedMember.issueBook(selectedBook);

            System.out.println("Book issued successfully for " + dueDays + " days.");
        }
    }


    // RETURN BOOK WITH LATE FEE
    public void returnBook(int bookId, int memberId, int daysTaken) {

        for (Book b : books) {

            if (b.getBookId() == bookId) {

                if (!b.isIssued()) {
                    System.out.println("Book was not issued.");
                    return;
                }

                int lateDays = daysTaken - b.getDueDays();

                if (lateDays > 0) {

                    int fee = lateDays * LATE_FEE_PER_DAY;

                    System.out.println("Late by " + lateDays + " days.");
                    System.out.println("Late Fee = " + fee);

                } else {
                    System.out.println("Book returned on time. No late fee.");
                }

                b.setIssued(false);
                b.setDueDays(0);

                for (Member m : members) {
                    if (m.getMemberId() == memberId) {
                        m.returnBook(b);
                    }
                }

                System.out.println("Book returned successfully.");
                return;
            }
        }

        System.out.println("Book not found.");
    }


    public void displayBooks() {

        System.out.println("\n------ BOOK LIST ------");

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            b.displayBook();
        }
    }


    public void displayMembers() {

        System.out.println("\n------ MEMBER LIST ------");

        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }

        for (Member m : members) {
            m.displayMember();
            System.out.println();
        }
    }
}


// Main Body Class
public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {

            System.out.println("\n====== Anas Khan Library  ======");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Display Books");
            System.out.println("6. Display Members");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    library.addBook(new Book(bookId, title, author));
                    break;


                case 2:

                    System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();

                    library.addMember(new Member(memberId, name));
                    break;


                case 3:

                    System.out.print("Enter Book ID to issue: ");
                    int bId = sc.nextInt();

                    System.out.print("Enter Member ID: ");
                    int mId = sc.nextInt();

                    System.out.print("Enter due days: ");
                    int dueDays = sc.nextInt();

                    library.issueBook(bId, mId, dueDays);
                    break;


                case 4:

                    System.out.print("Enter Book ID to return: ");
                    int rbId = sc.nextInt();

                    System.out.print("Enter Member ID: ");
                    int rmId = sc.nextInt();

                    System.out.print("Enter days taken by member: ");
                    int daysTaken = sc.nextInt();

                    library.returnBook(rbId, rmId, daysTaken);
                    break;


                case 5:
                    library.displayBooks();
                    break;

                case 6:
                    library.displayMembers();
                    break;

                case 7:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}