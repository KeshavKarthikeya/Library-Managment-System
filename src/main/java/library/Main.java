package library;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice = 0;

        do {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add New Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Books");
            System.out.println("4. Register Member");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. View Library Statistics");
            System.out.println("8. Exit");
            System.out.print("\nEnter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("ISBN: ");
                        String isbn = sc.nextLine();

                        System.out.print("Title: ");
                        String title = sc.nextLine();

                        System.out.print("Author: ");
                        String author = sc.nextLine();

                        System.out.print("Year: ");
                        int year = sc.nextInt();
                        sc.nextLine();

                        library.addBook(new Book(isbn, title, author, year));
                        break;

                    case 2:
                        library.displayAllBooks();
                        break;

                    case 3:
                        System.out.print("Enter search keyword: ");
                        String keyword = sc.nextLine();
                        library.searchBooks(keyword);
                        break;

                    case 4:
                        System.out.print("Member ID: ");
                        String id = sc.nextLine();

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        library.registerMember(new Member(id, name));
                        break;

                    case 5:
                        System.out.print("Enter ISBN: ");
                        String borrowIsbn = sc.nextLine();

                        System.out.print("Enter Member ID: ");
                        String memberId = sc.nextLine();

                        library.borrowBook(borrowIsbn, memberId);
                        break;

                    case 6:
                        System.out.print("Enter ISBN: ");
                        String returnIsbn = sc.nextLine();

                        library.returnBook(returnIsbn);
                        break;

                    case 7:
                        library.displayStatistics();
                        break;

                    case 8:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice! Please enter 1-8.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
            }

        } while (choice != 8);

        sc.close();
    }
}