package com.sk.management;
import java.io.Serializable;

public class Student implements Serializable {
    private long studentId;
    private String name;
    private int age;
    private String course;
    private String mobileNo;
    private Double gpa;

    public Student() {
        
    }
    public Student(long studentId, String name, int age, String course, String mobileNo, Double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.course = course;
        this.mobileNo = mobileNo;
        this.gpa = gpa;
    }

    public long getStudentId() {
        return studentId;
    }
    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }
    public String getMobileNo() {
        return mobileNo;
    }
    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }
    public Double getGpa() {
        return gpa;
    }
    public void setGpa(Double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Student [studentId=" + studentId + ", name=" + name + ", age=" + age + ", course=" + course
                + ", mobileNo=" + mobileNo + ", gpa=" + gpa + "]";
    }
    
    public String toCSVString() {
        //return studentId + "," + name + "," + age + "," + course + "," + mobileNo + "," + gpa;
        //return String.join(",", studentId, name, String.valueOf(age), course, mobileNo, String.valueOf(gpa));
        return String.join(FileManager.DELIMITER, String.valueOf(studentId), name, String.valueOf(age), course, mobileNo, String.valueOf(gpa));
    }

    public String toDisplay(int index) {
        return "S.No : "+ (index + 1) + "   S.ID: " + studentId + "   Name : " + name + "   Age : " + age + "   Course : " + course
                + "   Mobile No : " + mobileNo + "   GPA : " + gpa;
    }
    
    
}
