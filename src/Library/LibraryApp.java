package Library;

import java.util.Scanner;

public class LibraryApp {

    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n-------- Library Management System --------");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. List All Books");
            System.out.println("4. Search Book by Title");
            System.out.println("5. Register User");
            System.out.println("6. List All Users");
            System.out.println("7. Borrow Book");
            System.out.println("8. Return Book");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ISBN: ");
                    String ISBN = scanner.nextLine();
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(ISBN, title, author));
                }
                case 2 -> {
                    System.out.print("Enter ISBN to remove: ");
                    library.removeBook(scanner.nextLine());
                }
                case 3 -> library.listAllBooks();
                case 4 -> {
                    System.out.print("Enter title to search: ");
                    library.searchByTitle(scanner.nextLine());
                }
                case 5 -> {
                    System.out.print("Enter User ID: ");
                    String userId = scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    library.registerUser(new User(userId, name));
                }
                case 6 -> library.listAllUsers();
                case 7 -> {
                    System.out.print("Enter User ID: ");
                    String userId = scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    library.borrowBook(userId, isbn);
                }
                case 8 -> {
                    System.out.print("Enter User ID: ");
                    String userId = scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    library.returnBook(userId, isbn);
                }
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        scanner.close();
    }
}