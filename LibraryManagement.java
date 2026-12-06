import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    void display() {
        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println();
    }
}

public class LibraryManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Book> books = new ArrayList<>();
        HashMap<Integer, Book> map = new HashMap<>();

        int choice = 0;

        do {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Display Books");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1: {
                        System.out.print("Enter Book ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        if (map.containsKey(id)) {
                            System.out.println("Book ID already exists.");
                            break;
                        }

                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author Name: ");
                        String author = sc.nextLine();

                        Book book = new Book(id, title, author);

                        books.add(book);
                        map.put(id, book);

                        System.out.println("Book added successfully.");
                        break;
                    }

                    case 2: {
                        System.out.print("Enter Book ID to delete: ");
                        int id = Integer.parseInt(sc.nextLine());

                        Book removed = map.remove(id);

                        if (removed != null) {
                            books.remove(removed);
                            System.out.println("Book deleted successfully.");
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;
                    }

                    case 3: {
                        System.out.print("Enter Book ID to search: ");
                        int id = Integer.parseInt(sc.nextLine());

                        Book book = map.get(id);

                        if (book != null) {
                            book.display();
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;
                    }

                    case 4: {
                        System.out.print("Enter Book ID to update: ");
                        int id = Integer.parseInt(sc.nextLine());

                        Book book = map.get(id);

                        if (book != null) {
                            System.out.print("Enter new title: ");
                            book.title = sc.nextLine();

                            System.out.print("Enter new author: ");
                            book.author = sc.nextLine();

                            System.out.println("Book updated successfully.");
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;
                    }

                    case 5:
                        if (books.isEmpty()) {
                            System.out.println("Library is empty.");
                        } else {
                            for (Book book : books) {
                                book.display();
                            }
                        }
                        break;

                    case 6:
                        System.out.println("Exiting Library Management.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }

        } while (choice != 6);

        sc.close();
    }
}