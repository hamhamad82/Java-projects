

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class project3 {

    public static void main(String[] args) {
        String[] books = new String[50];
        int count = 0;
        
        // File Reading and Array Storage
        try {
            File file = new File("d:\\New Text Document.txt");
            Scanner inputFile = new Scanner(file);

            while (inputFile.hasNextLine() && count < books.length) {
                books[count] = inputFile.nextLine();
                count++;
            }
            inputFile.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error : file not found");
        }
        
        System.out.println("Books from file :");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + books[i]);
        }
        
        Scanner input = new Scanner(System.in);
        int choice = 0;

        // Menu System loop
        do {
            // Display Menu
            System.out.println("\n==== LIBRARY MENU ====");
            System.out.println("1. Display all books");
            System.out.println("2. Add a new book");
            System.out.println("3. Search for a book");
            System.out.println("4. Remove a book");
            System.out.println("5. Count total books");
            System.out.println("6. Save and Exit");
            System.out.print("Choose an option (1-6): ");

            // Input handling for menu choice
            if (input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine(); 
            } else {
                System.out.println("Invalid menu choice. Please enter a number (1-6).");
                input.nextLine(); 
                choice = 0;
                continue;
            }

            // Menu Choices Switch
            switch (choice) {
                case 1: // Display all books
                    System.out.println("\n--- Current Books ---");
                    if (count == 0) {
                        System.out.println("The library is empty.");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println((i + 1) + ". " + books[i]);
                        }
                    }
                    break;

                case 2: // Add a new book
                    if (count < books.length) {
                        System.out.print("Enter new book title: ");
                        String newBook = input.nextLine();
                        books[count] = newBook;
                        count++;
                        System.out.println("Book added successfully: " + newBook);
                    } else {
                        System.out.println("Library is full! Cannot add more books.");
                    }
                    break;

                case 3: // Search for a book
                    System.out.print("Enter book title to search: ");
                    String searchTitle = input.nextLine();
                    int searchIdx = -1;
                    for (int i = 0; i < count; i++) {
                        if (books[i].equalsIgnoreCase(searchTitle)) {
                            searchIdx = i;
                            break;
                        }
                    }
                    if (searchIdx != -1) {
                        System.out.println("Book found at position " + (searchIdx + 1) + ": " + books[searchIdx]);
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 4: // Remove a book
                    System.out.print("Enter book number to remove (1 to " + count + "): ");
                    int removeIdx = -1;
                    if (input.hasNextInt()) {
                        removeIdx = input.nextInt();
                        input.nextLine();
                    } else {
                        System.out.println("Invalid input. Please enter a number.");
                        input.nextLine();
                        break;
                    }

                    if (removeIdx >= 1 && removeIdx <= count) {
                        // Shift elements left
                        for (int i = removeIdx - 1; i < count - 1; i++) {
                            books[i] = books[i + 1];
                        }
                        books[count - 1] = null;
                        count--;
                        System.out.println("Book number " + removeIdx + " removed successfully.");
                    } else {
                        System.out.println("Invalid book number. No book removed.");
                    }
                    break;

                case 5: // Count total books
                    System.out.println("Total number of books in the library: " + count);
                    break;

                case 6: // Save and Exit
                    try {
                        PrintWriter writer = new PrintWriter("books3.txt");
                        for (int i = 0; i < count; i++) {
                            writer.println(books[i]);
                        }
                        writer.close();
                        System.out.println("Books saved to books3.txt. Exiting system...");
                    } catch (FileNotFoundException e) {
                        System.out.println("Error saving file. Data may be lost.");
                    }
                    break;

                default: // Invalid choice
                    System.out.println("Invalid choice: " + choice + ". Please select an option from 1 to 6.");
            }
        } while (choice != 6);

        
    }
}