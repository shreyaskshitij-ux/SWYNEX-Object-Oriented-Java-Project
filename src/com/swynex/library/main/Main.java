
package com.swynex.library.main;

import java.util.Scanner;

import com.swynex.library.exception.BookNotFoundException;
import com.swynex.library.model.Book;
import com.swynex.library.model.StudentMember;
import com.swynex.library.model.FacultyMember;
import com.swynex.library.model.LibraryUser;
import com.swynex.library.service.LibraryService;

public class Main 
{
    private static Scanner scanner = new Scanner(System.in);
    private static LibraryService library = new LibraryService();

    public static void main(String[] args) 
       {
        int choice;
        System.out.println("**********************************");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM");
        System.out.println("**********************************");

        do 
          {
            displayMenu();
            choice = readInt("Enter your choice: ");
            switch (choice) 
               {
                case 1:
                    addBook();
                    break;
                case 2:
                    library.viewAllBooks();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    registerStudent();
                    break;
                case 5:
                    registerFaculty();
                    break;
                case 6:
                    library.viewAllUsers();
                    break;
                case 7:
                    issueBook();
                    break;
                case 8:
                    returnBook();
                    break;
                case 9:
                    library.viewIssueRecords();
                    break;
                case 10:
                    System.out.println("Thank you for using Library Management System!");
                    break;
            }

        }
        while (choice != 10);
        scanner.close();
    }

    private static void displayMenu() 
       {
        System.out.println("\n***************** MAIN MENU ****************");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Search Book");
        System.out.println("4. Register Student Member");
        System.out.println("5. Register Faculty Member");
        System.out.println("6. View All Members");
        System.out.println("7. Issue Book");
        System.out.println("8. Return Book");
        System.out.println("9. View Issue History");
        System.out.println("10. Exit");
        System.out.println("************************************************");
    }


private static void addBook() {

    int id = readInt("Enter Book ID: ");

    if (id <= 0) {
        System.out.println("Book ID must be greater than zero!");
        return;
    }

    System.out.print("Enter Book Title: ");
    String title = scanner.nextLine().trim();

    if (title.isEmpty()) {
        System.out.println("Book title cannot be empty!");
        return;
    }

    System.out.print("Enter Author Name: ");
    String author = scanner.nextLine().trim();

    if (author.isEmpty()) {
        System.out.println("Author name cannot be empty!");
        return;
    }

    double price = readDouble("Enter Book Price: ");

    if (price <= 0) {
        System.out.println("Book price must be greater than zero!");
        return;
    }

    Book book = new Book(id, title, author, price);

    library.addBook(book);
}


    private static void searchBook() 
          {
        int id = readInt("Enter Book ID to search: ");

        try 
           {
            Book book = library.searchBook(id);
            System.out.println("\nBook Found!");
            System.out.println(book);

        } 
        catch (BookNotFoundException e) 
        {
            System.out.println(e.getMessage());
        }
    }
    
    private static void registerStudent() 
       {
        int id = readInt("Enter Student ID: ");
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Course Name: ");
        String course = scanner.nextLine();
        LibraryUser student = new StudentMember(id, name, email, course);

        library.registerUser(student);
    }

    private static void registerFaculty() 
          {
        int id = readInt("Enter Faculty ID: ");
        System.out.print("Enter Faculty Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        LibraryUser faculty = new FacultyMember(id, name, email, department);

        library.registerUser(faculty);
    }

private static void issueBook()
{

    int bookId = readInt("Enter Book ID to issue: ");
    int userId = readInt("Enter Member ID: ");

    try
      {
        library.issueBook(bookId, userId);
    } 
    catch (BookNotFoundException e) 
      {
        System.out.println(e.getMessage());
    }
}


private static void returnBook() 
  
{
    int id = readInt("Enter Book ID to return: ");

    try {
        library.returnBook(id);
    }
    catch (BookNotFoundException e) {
        System.out.println(e.getMessage());
    }
}



private static int readInt(String message) 
{

    while (true) 
      
        try {
            System.out.print(message);
            return Integer.parseInt(scanner.nextLine().trim());
        }
        catch (NumberFormatException e) {
            System.out.println("Please enter a valid integer!");
        }
    }

private static double readDouble(String message) {

    while (true) {
        try {
            System.out.print(message);

            double value = Double.parseDouble(scanner.nextLine().trim());

            if (!Double.isFinite(value)) {
                System.out.println("Please enter a valid price!");
                continue;
            }

            return value;
        }
        catch (NumberFormatException e) {
            System.out.println("Please enter a valid price!");
        }
    }
}
}

