package com.vtech.association.combined;

public class College {

    private String collegeName;
    private Student student;    
    private Department department; 

    public College(String collegeName, String studentName, Department department) {
        super();
        this.collegeName = collegeName;
        this.student = new Student(studentName); 
        this.department = department;           
    }

    public void display() {
        System.out.println("College Name: " + this.collegeName);
        System.out.println("Student Name: " + this.student.getName());
        System.out.println("Department Name: " + this.department.getDeptName());
    }
}