package library;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FileHandler {

    private static final String DATA_DIR     = resolveDataDir();
    private static final String BOOKS_FILE   = DATA_DIR + "books.txt";
    private static final String MEMBERS_FILE = DATA_DIR + "members.txt";

    // Resolve data/ folder by walking up from current working directory
    private static String resolveDataDir() {
        File dir = new File(System.getProperty("user.dir"));
        while (dir != null) {
            File dataDir = new File(dir, "data");
            if (dataDir.exists() && dataDir.isDirectory()) {
                return dataDir.getAbsolutePath() + File.separator;
            }
            dir = dir.getParentFile();
        }
        new File("data").mkdirs();
        return "data" + File.separator;
    }

    // ─── Save Books ───────────────────────────────────────────────────────────

    public void saveBooks(ArrayList<Book> books) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOKS_FILE))) {
            for (Book book : books) {
                writer.write(
                    book.getIsbn()       + "," +
                    book.getTitle()      + "," +
                    book.getAuthor()     + "," +
                    book.getYear()       + "," +
                    book.isAvailable()   + "," +
                    book.getBorrowedBy() + "," +
                    (book.getDueDate() == null ? "null" : book.getDueDate())
                );
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    // ─── Load Books ───────────────────────────────────────────────────────────

    public ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();
        File file = new File(BOOKS_FILE);
        if (!file.exists()) return books;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] d = line.split(",", -1);
                if (d.length < 7) continue;
                try {
                    Book book = new Book(d[0], d[1], d[2], Integer.parseInt(d[3]));
                    book.setAvailable(Boolean.parseBoolean(d[4]));
                    book.setBorrowedBy(d[5]);
                    if (!d[6].equals("null") && !d[6].isEmpty()) {
                        book.setDueDate(LocalDate.parse(d[6]));
                    }
                    books.add(book);
                } catch (Exception e) {
                    System.out.println("Skipping bad book record: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading books: " + e.getMessage());
        }
        return books;
    }

    // ─── Save Members ─────────────────────────────────────────────────────────

    public void saveMembers(ArrayList<Member> members) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(MEMBERS_FILE))) {
            for (Member member : members) {
                String borrowed = String.join(";", member.getBorrowedBooks());
                writer.write(member.getId() + "," + member.getName() + "," + borrowed);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving members: " + e.getMessage());
        }
    }

    // ─── Load Members ─────────────────────────────────────────────────────────

    public ArrayList<Member> loadMembers() {
        ArrayList<Member> members = new ArrayList<>();
        File file = new File(MEMBERS_FILE);
        if (!file.exists()) return members;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] d = line.split(",", -1);
                if (d.length < 2) continue;
                try {
                    Member member = new Member(d[0], d[1]);
                    if (d.length > 2 && !d[2].isEmpty()) {
                        for (String isbn : d[2].split(";")) {
                            member.borrowBook(isbn.trim());
                        }
                    }
                    members.add(member);
                } catch (Exception e) {
                    System.out.println("Skipping bad member record: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading members: " + e.getMessage());
        }
        return members;
    }
}