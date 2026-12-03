
package com.swynex.library.model;

import java.time.LocalDate;

public class IssueRecord 
{

    private Book book;
    private LibraryUser member;
    private LocalDate issueDate;
    private LocalDate returnDate;

   
    public IssueRecord(Book book, LibraryUser member)
        {
        this.book = book;
        this.member = member;
        this.issueDate = LocalDate.now();
        this.returnDate = null;
    }

    public Book getBook()
         {
        return book;
    }

    public LibraryUser getMember() 
   {
        return member;
     }
    public LocalDate getIssueDate() 
       {
        return issueDate;
    }
    public LocalDate getReturnDate() 
         {
        return returnDate;
    }

    public void markReturned() 
        {
        this.returnDate = LocalDate.now();
    }

    @Override
    public String toString() 
       {
        return "\nBook: " + book.getTitle() + "\nMember: " + member.getUserName() + "\nIssue Date: " + issueDate + "\nReturn Date: " + (returnDate == null ? "Not Returned" : returnDate);
    }
}
