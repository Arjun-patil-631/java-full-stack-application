package model;

public class Student {

    private String rollNo;
    private String name;
    private String phoneNo;
    private int year;
    private String email;
    private String department;

    // Parameterized Constructor
    public Student(String rollNo, String name, String phoneNo,
                   int year, String email, String department) {

        this.rollNo = rollNo;
        this.name = name;
        this.phoneNo = phoneNo;
        this.year = year;
        this.email = email;
        this.department = department;
    }

    // Getters
    public String getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public int getYear() {
        return year;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // Display Student Details
    public void displayStudent() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phoneNo);
        System.out.println("Year: " + year);
        System.out.println("Email: " + email);
        System.out.println("Department: " + department);
    }
}