package org.example;

import java.util.Scanner;

// If you're feeling more advanced, we can use methods to break up
// our code so everything isn't crammed into main
public class MainAdvanced
{
    static Book[] books = new Book[] {
            new Book(1, "978-0-547-92822-7", "The Hobbit", "", false),
            new Book(2, "978-0-7653-0633-5", "The Name of the Wind", "", false),
            new Book(3, "978-0-765-31178-5", "The Way of Kings", "", false),
            new Book(4, "978-0-441-00651-1", "A Wizard of Earthsea", "", false),
            new Book(5, "978-0-316-03969-9", "The Final Empire", "", false),
            new Book(6, "978-0-765-34547-6", "The Eye of the World", "", false),
            new Book(7, "978-0-06-223814-8", "The Fifth Season", "", false),
            new Book(8, "978-0-441-17271-9", "Dune", "", false),
            new Book(9, "978-0-553-29337-8", "Foundation", "", false),
            new Book(10, "978-0-316-12908-4", "Ender's Game", "", false),
            new Book(11, "978-0-7653-7701-4", "The Martian", "", false),
            new Book(12, "978-0-553-38256-3", "Neuromancer", "", false),
            new Book(13, "978-0-316-33873-2", "Project Hail Mary", "", false),
            new Book(14, "978-0-374-28906-4", "Snow Crash", "", false),
            new Book(15, "978-0-307-74342-1", "Gone Girl", "", false),
            new Book(16, "978-0-7432-7356-5", "The Da Vinci Code", "", false),
            new Book(17, "978-0-525-53890-3", "The Silent Patient", "", false),
            new Book(18, "978-0-7432-3442-2", "The Bourne Identity", "", false),
            new Book(19, "978-1-501-17535-6", "The Woman in the Window", "", false),
            new Book(20, "978-0-316-01657-7", "The Girl with the Dragon Tattoo", "", false)
    };

    static Scanner scan = new Scanner(System.in);
    static String input;

    public static void main(String[] args)
    {
        while(true)
        {
            System.out.println("1. Display all books");
            System.out.println("2. Display checked out books");
            System.out.println("3. Check out book");
            System.out.println("4. Exit");
            input = scan.nextLine();
            switch (input)
            {
                case "1":
                    displayAllBooks();
                    break;
                case "2":
                    displayBooksByStatus(false, scan);
                    break;
                case "3":
                    checkOutBook(scan);
                    break;
                case "4":
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid input");
            }
        }
    }

    // the main is static, so these methods must also be static
    // the book class methods will NOT be static
    public static void displayAllBooks()
    {
        for (Book book : books) {
            System.out.println("ID: " + book.getId() + " ISBN: " + book.getIsbn() + " Title: " + book.getTitle());
        }
    }

    public static void displayBooksByStatus(boolean isCheckedIn, Scanner scanner)
    {
        // First, display all matching books
        for (Book book : books)
        {
            if (book.isCheckedOut() != isCheckedIn)
            {
                System.out.println("ID: " + book.getId() + " ISBN: " + book.getIsbn() + " Title: " + book.getTitle());
                if (book.isCheckedOut())
                {
                    System.out.println("Checked out by: " + book.getCheckedOutTo());
                }
            }
        }

        // THEN ask what they want to do (if showing checked out books)
        if (!isCheckedIn) {
            System.out.println("Press C to check in a book");
            System.out.println("Press X to go back to the home screen");
            String input = scanner.nextLine();
            switch (input.toUpperCase()) {
                case "C":
                    checkInBook(scanner);
                    break;
                case "X":
                    break;
                default:
                    System.out.println("Invalid input");
            }
        }
    }

    public static void checkInBook(Scanner scanner) {
        // Yes, pass the scanner from the main method into this method
        // Use it to ask the person for their name, then use the
        // book's check-in method
        System.out.println("Enter the ID of the book you want to check in");
        int id = scanner.nextInt();
        scanner.nextLine();
        for (Book book : books)
        {
            if (book.getId() == id)
            {
                book.checkIn();
                book.setCheckedOutTo("");
                System.out.println("Book with ID " + book.getId() + " checked in");
            }
        }
    }

    public static void checkOutBook(Scanner scanner) {
        System.out.print("Enter the book ID to check out: ");
        int bookId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        for (Book book : books)
        {
            if (book.getId() == bookId)
            {
                if (book.isCheckedOut())
                {
                    System.out.println("Sorry, this book is already checked out.");
                } else {
                    book.setCheckedOutTo(name);
                    book.setCheckedOut(true);
                    System.out.println("Book checked out successfully to " + name);
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

}

