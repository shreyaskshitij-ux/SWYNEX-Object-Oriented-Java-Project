package com.swynex.library.model;

public class Book 
	{
        private int bookId;
        private String title;
        private String author;
        private double price ;
        private boolean available;
        
        public Book(int bookId , String title , String author , double price )
        {
        	this.bookId = bookId;
        	this.title = title;
        	this.author = author;
        	this.price = price;
        	this.available = true;
        }
        
	        public int getBookId() 
	          {
	            return bookId;
	        }
	
	        public String getTitle()
	        {
	            return title;
	        }
	
	      public void setTitle(String title) 
	      {
	            this.title = title;
	        }

        public String getAuthor() 
         {
            return author;
             }

        public void setAuthor(String author) 
         {
            this.author = author;
        }

           public double getPrice()
          {
            return price;
        }

        public void setPrice(double price) 
         {
            this.price = price;
        }

        public boolean isAvailable()
          {
            return available;
        }

        public void setAvailable(boolean available)
         {
            this.available = available;
        }

      
        @Override
        public String toString()
        {
            return "Book ID: " + bookId + "\nTitle: " + title + "\nAuthor: " + author + "\nPrice: " + price + "\nAvailable: " + available;
        }
}
