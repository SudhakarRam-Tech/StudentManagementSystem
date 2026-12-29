package com.sk.management;

public interface Operations {
    public void addStudent(Student student);
    public void removeStudent(long studentId);
    public Student getStudent(long studentId);
    public void updateStudent();
    public void displayAllStudents();
}
