
package com.swynex.library.model;


public abstract class LibraryUser 
		{
    private int userId;
    private String userName;
    private String email;

    public LibraryUser(int userId, String userName, String email)
      {
        this.userId = userId;
        this.userName = userName;
        this.email = email;
    }

   
    public int getUserId()
      {
        return userId;
    }

    public String getUserName() 
       {
        return userName;
    }

    public String getEmail() 
       {
        return email;
    }

  
    public abstract String getUserType();

    public void displayUserDetails() 
       {
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
        System.out.println("Email: " + email);
        System.out.println("User Type: " + getUserType());
    }
}
