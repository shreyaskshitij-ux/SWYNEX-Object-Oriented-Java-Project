
package com.swynex.library.model;

public class FacultyMember extends LibraryUser 
      {
    private String department;

    public FacultyMember(int userId, String userName, String email, String department) 
        {
        super(userId, userName, email);
        this.department = department;
    }

    public String getDepartment() 
      {
        return department;
    }
    public void setDepartment(String department) 
       {
        this.department = department;
    }
    @Override
    public String getUserType()
      {
        return "Faculty Member";
    }
    @Override
    public void displayUserDetails() {
        super.displayUserDetails();
        System.out.println("Department: " + department);
    }
}
