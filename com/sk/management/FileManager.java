package com.sk.management;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class FileManager {
    private final String STUDENT_FILE = "students.txt";
    public static final String DELIMITER = "||";

    public List<Student> loadStudentData() {
        List<Student> students = new ArrayList<> ();
        File file = new File(STUDENT_FILE);
        try {
            if (file.createNewFile()) {
                //System.out.println("Student data file created: " + file.getAbsolutePath());
                return students;
            } else {
                //System.out.println("Student data file created: " + file.getAbsolutePath());
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while((line = reader.readLine()) != null) {
                    String[] data = line.split(Pattern.quote(DELIMITER));
                    //System.out.println("Reading line: " + data.length);
                    if (data.length == 6) {
                        long studentId = Long.parseLong(data[0]);
                        String name = data[1];
                        int age = Integer.parseInt(data[2]);
                        String course = data[3];
                        String mobileNo = data[4];
                        double gpa = Double.parseDouble(data[5]);
                        Student student = new Student(studentId, name, age, course, mobileNo, gpa);
                        students.add(student);
                    }
                }
                reader.close();
            }
        } catch (Exception e) {
            throw new RuntimeException("Error loading student data: " + e.getMessage());
        }
        return students;
        
    }
    public void saveStudentData(String studentData) {
        // Code to save student data to the file
        File file = new File(STUDENT_FILE);
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(file,true));
            writer.write(studentData);
            writer.newLine();
            writer.close();
        } catch (Exception e) {
            System.out.println("Failed to save student data: " + e.getMessage());
        }
        
    }

    public void updateStudentData(List<Student> studentData) {
        // Code to save student data to the file
        File file = new File(STUDENT_FILE);
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(file, false));//clear and write
            for (Student student : studentData) {
                writer.write(student.toCSVString());
                writer.newLine();
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Failed to save student data: " + e.getMessage());
        }
    }
    
    
}
