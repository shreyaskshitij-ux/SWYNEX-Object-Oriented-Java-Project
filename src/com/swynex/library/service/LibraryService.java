
package com.swynex.library.service;


import java.util.ArrayList;
import java.util.List;

import com.swynex.library.exception.BookNotFoundException;
import com.swynex.library.model.Book;
import com.swynex.library.model.LibraryUser;
import com.swynex.library.model.IssueRecord;

public class LibraryService 
   {
    private List<Book> books = new ArrayList<>();
    private List<LibraryUser> users = new ArrayList<>();
    private List<IssueRecord> issueRecords = new ArrayList<>();

public void addBook(Book book)
{
    if (book.getBookId() <= 0) 
       {
        System.out.println("Invalid Book ID!");
        return;
    }
    for (Book existingBook : books) 
    {
        if (existingBook.getBookId() == book.getBookId())
             {
            System.out.println("Book ID already exists!");
            return;
        }
    }

    books.add(book);

    System.out.println("Book added successfully!");
}

    public void viewAllBooks() 
    {
        if (books.isEmpty()) 
        {
            System.out.println("No books available.");
            return;
        }
        for (Book book : books) 
        {
            System.out.println("----------------------");
            System.out.println(book);
        }
    }



public Book searchBook(int bookId) {

    for (Book book : books) {
        if (book.getBookId() == bookId) {
            return book;
        }
    }

    throw new BookNotFoundException("Book not found with ID: " + bookId);
}


public void registerUser(LibraryUser user) 
{
    if (user.getUserId() <= 0) 
       {
        System.out.println("Invalid Member ID!");
        return;
          }

    if (user.getUserName() == null || user.getUserName().trim().isEmpty()) 
       {
        System.out.println("Member name cannot be empty!");
        return;
    }

    if (user.getEmail() == null ||
    	    !user.getEmail().trim().matches(
    	        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

    	    System.out.println("Please enter a valid email!");
    	    return;
    	}

    for (LibraryUser existingUser : users) 
    {
        if (existingUser.getUserId() == user.getUserId()) 
        {
            System.out.println("Member ID already exists!");
            return;
        }
    }

    users.add(user);

    System.out.println("Member registered successfully!");
}

    public void viewAllUsers() 
    {

        if (users.isEmpty()) 
        {
            System.out.println("No members registered.");
            return;
          }

        for (LibraryUser user : users) 
        {
            System.out.println("+++++++++++++++++++++++++++++++++++++++++++");
            user.displayUserDetails();
        }
    }


public void issueBook(int bookId, int userId) 
{

    Book book = searchBook(bookId);
    if (!book.isAvailable()) 
         {
        System.out.println("Book is already issued!");
        return;
    }

    LibraryUser member = null;
    for (LibraryUser user : users) 
        {
        if (user.getUserId() == userId) 
        
     {
            member = user;
            break;
        }
    }

    if (member == null) 
  {
        System.out.println("Member not found!");
        return;
    }

    book.setAvailable(false);

    IssueRecord record = new IssueRecord(book, member);
    issueRecords.add(record);

    System.out.println("Book issued successfully!");
    System.out.println("Issued To: " + member.getUserName());
}


public void returnBook(int bookId) 
{
    Book book = searchBook(bookId);

    if (book.isAvailable())
        {
        System.out.println("This book was not issued.");
        return;
    }

    for (IssueRecord record : issueRecords)
         {
        if (record.getBook().getBookId() == bookId
                && record.getReturnDate() == null) 
             {

            record.markReturned();
            book.setAvailable(true);

            System.out.println("Book returned successfully!");
            System.out.println(record);

            return;
        }
    }
         
    System.out.println("Active issue record not found!");
}
      public void viewIssueRecords() 
      {
    if (issueRecords.isEmpty()) 
         {
        System.out.println("No issue records found.");
        return;
    }

    System.out.println("\n===== BOOK ISSUE HISTORY =====");

    for (IssueRecord record : issueRecords) {
        System.out.println("----------------------------");
        System.out.println(record);
    }
}

    }

