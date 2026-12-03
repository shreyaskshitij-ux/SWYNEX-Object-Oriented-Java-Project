
package com.swynex.library.model;

public class StudentMember extends LibraryUser 
{

    private String courseName;

    public StudentMember(int userId, String userName, String email, String courseName) 
    {
        super(userId, userName, email);
        this.courseName = courseName;
    }
    public String getCourseName() 
    {
        return courseName;
    }
    public void setCourseName(String courseName) 
    {
        this.courseName = courseName;
    }
    @Override
    public String getUserType() 
    {
        return "Student Member";
    }
    @Override
    public void displayUserDetails() 
    {
        super.displayUserDetails();
        System.out.println("Course: " + courseName);
    }
}
