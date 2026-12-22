package libary;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // ---------- Books ----------

    static void addBook(Scanner sc) {
        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("Author: ");
        String author = sc.nextLine();

        System.out.print("Total copies: ");
        int copies = Integer.parseInt(sc.nextLine());

        BookDAO.addBook(new Book(author, title, copies));
        System.out.println("Book added.");
    }

    static void printBook(Book b) {
        System.out.println(b.getid() + " | " + b.getTitle() + " | " + b.getAuthor()
                + " | Available: " + b.getAvailableCopies() + "/" + b.getTotalCopies());
    }

    static void printBooks(ArrayList<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        for (Book b : books) {
            printBook(b);
        }
    }

    static void listBooks() {
        printBooks(BookDAO.getAllBooks());
    }

    static void searchByTitle(Scanner sc) {
        System.out.print("Enter title keyword: ");
        printBooks(BookDAO.searchBooksByTitle(sc.nextLine()));
    }

    static void searchByAuthor(Scanner sc) {
        System.out.print("Enter author keyword: ");
        printBooks(BookDAO.searchBooksByAuthor(sc.nextLine()));
    }

    // ---------- Members ----------

    static void registerMember(Scanner sc) {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        MemberDAO.addMember(new Member(name, email));
        System.out.println("Member registered.");
    }

    static void listMembers() {
        ArrayList<Member> members = MemberDAO.getAllMembers();
        if (members.isEmpty()) {
            System.out.println("No members found.");
            return;
        }
        for (Member m : members) {
            System.out.println(m.getId() + " | " + m.getName() + " | " + m.getEmail());
        }
    }

    // ---------- Issue / Return ----------

    static void issueBook(Scanner sc) {
        System.out.print("Enter member id: ");
        int memberId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter book id: ");
        int bookId = Integer.parseInt(sc.nextLine());

        System.out.println(Library.issueBook(bookId, memberId));
    }

    static void returnBook(Scanner sc) {
        System.out.print("Enter member id: ");
        int memberId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter book id: ");
        int bookId = Integer.parseInt(sc.nextLine());

        System.out.println(Library.returnBook(bookId, memberId));
    }

    static void showBorrowed(Scanner sc) {
        System.out.print("Enter member id: ");
        int memberId = Integer.parseInt(sc.nextLine());

        ArrayList<Transaction> list = TransactionDAO.findBorrowedByMember(memberId);
        if (list.isEmpty()) {
            System.out.println("No books currently borrowed.");
            return;
        }
        for (Transaction t : list) {
            Book b = BookDAO.findById(t.getBookId());
            String title = (b == null) ? "Unknown" : b.getTitle();
            System.out.println("Book " + t.getBookId() + " | " + title
                    + " | Issued on: " + t.getIssueDate());
        }
    }

    // ---------- Menu ----------

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add book");
            System.out.println("2. List all books");
            System.out.println("3. Search books by title");
            System.out.println("4. Search books by author");
            System.out.println("5. Register member");
            System.out.println("6. List members");
            System.out.println("7. Issue book");
            System.out.println("8. Return book");
            System.out.println("9. Show books borrowed by a member");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            String input = sc.nextLine().trim();

            try {
                switch (input) {
                    case "1": addBook(sc); break;
                    case "2": listBooks(); break;
                    case "3": searchByTitle(sc); break;
                    case "4": searchByAuthor(sc); break;
                    case "5": registerMember(sc); break;
                    case "6": listMembers(); break;
                    case "7": issueBook(sc); break;
                    case "8": returnBook(sc); break;
                    case "9": showBorrowed(sc); break;
                    case "0":
                        running = false;
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (RuntimeException e) {
                System.out.println("Something went wrong: " + e.getMessage());
            }
        }

        sc.close();
    }
}