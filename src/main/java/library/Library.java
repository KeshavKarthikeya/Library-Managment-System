package library;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Library {

    private ArrayList<Book>   books;
    private ArrayList<Member> members;
    private FileHandler fileHandler;

    public Library() {
        fileHandler = new FileHandler();
        books   = fileHandler.loadBooks();
        members = fileHandler.loadMembers();
        System.out.println("Loaded " + books.size() + " books and " + members.size() + " members");
    }

    // ─── Add Book ─────────────────────────────────────────────────────────────

    public void addBook(Book book) {
        for (Book b : books) {
            if (b.getIsbn().equals(book.getIsbn())) {
                System.out.println("Book with same ISBN already exists!");
                return;
            }
        }
        books.add(book);
        fileHandler.saveBooks(books);
        System.out.println("Book added successfully: " + book.getTitle());
    }

    // ─── Remove Book ──────────────────────────────────────────────────────────

    public void removeBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book == null) {
            System.out.println("Book not found with ISBN: " + isbn);
            return;
        }
        books.remove(book);
        fileHandler.saveBooks(books);
        System.out.println("Book removed successfully");
    }

    // ─── View All Books ───────────────────────────────────────────────────────

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("\n=== ALL BOOKS ===");
        System.out.println("Total books: " + books.size());
        System.out.println("-".repeat(80));
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }

    // ─── Search Books ─────────────────────────────────────────────────────────

    public void searchBooks(String keyword) {
        System.out.println("\n=== SEARCH RESULTS ===");
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())
             || book.getAuthor().toLowerCase().contains(keyword.toLowerCase())
             || book.getIsbn().contains(keyword)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found matching: " + keyword);
        }
    }

    // ─── Register Member ──────────────────────────────────────────────────────

    public void registerMember(Member member) {
        for (Member m : members) {
            if (m.getId().equals(member.getId())) {
                System.out.println("Member ID already exists!");
                return;
            }
        }
        members.add(member);
        fileHandler.saveMembers(members);
        System.out.println("Member registered successfully: " + member.getName());
    }

    // ─── Borrow Book ─────────────────────────────────────────────────────────

    public void borrowBook(String isbn, String memberId) {
        Book   book   = findBookByIsbn(isbn);
        Member member = findMemberById(memberId);

        if (book == null)   { System.out.println("Book not found!"); return; }
        if (member == null) { System.out.println("Member not found!"); return; }
        if (!book.isAvailable()) {
            System.out.println("Book is already borrowed!");
            return;
        }

        book.setAvailable(false);
        book.setBorrowedBy(memberId);
        book.setDueDate(LocalDate.now().plusWeeks(2));
        member.borrowBook(isbn);

        fileHandler.saveBooks(books);
        fileHandler.saveMembers(members);

        System.out.println("Book borrowed successfully!");
        System.out.println("Due date: " + book.getDueDate());
    }

    // ─── Return Book ──────────────────────────────────────────────────────────

    public void returnBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book == null)      { System.out.println("Book not found!"); return; }
        if (book.isAvailable()){ System.out.println("Book was not borrowed."); return; }

        Member member = findMemberById(book.getBorrowedBy());
        if (member != null) member.returnBook(isbn);

        double fine = calculateFine(book);

        book.setAvailable(true);
        book.setBorrowedBy("");
        book.setDueDate(null);

        fileHandler.saveBooks(books);
        fileHandler.saveMembers(members);

        System.out.println("Book returned successfully!");
        if (fine > 0) {
            System.out.println("Overdue Fine: Rs." + fine);
        }
    }

    // ─── Statistics ───────────────────────────────────────────────────────────

    public void displayStatistics() {
        long available = 0, borrowed = 0, overdue = 0;
        for (Book book : books) {
            if (book.isAvailable()) available++;
            else {
                borrowed++;
                if (book.isOverdue()) overdue++;
            }
        }
        System.out.println("\n=== LIBRARY STATISTICS ===");
        System.out.println("Total Books: "        + books.size());
        System.out.println("Available Books: "    + available);
        System.out.println("Borrowed Books: "     + borrowed);
        System.out.println("Registered Members: " + members.size());
        System.out.println("Overdue Books: "      + overdue);
    }

    // ─── Helpers ──────────────────────────────────────────────────────────────

    public Book findBookByIsbn(String isbn) {
        for (Book book : books)
            if (book.getIsbn().equals(isbn)) return book;
        return null;
    }

    private Member findMemberById(String id) {
        for (Member member : members)
            if (member.getId().equals(id)) return member;
        return null;
    }

    private double calculateFine(Book book) {
        if (book.getDueDate() == null || !book.isOverdue()) return 0;
        long daysLate = ChronoUnit.DAYS.between(book.getDueDate(), LocalDate.now());
        return daysLate * 5.0;
    }
}