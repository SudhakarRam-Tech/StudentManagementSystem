package com.sk.management;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class StudentManagement implements Operations, Inputs {
    public static List<Student> studentDetails = new ArrayList<>();
    public static FileManager fileManager; 
    private static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        fileManager = new FileManager();
        IO.println("Welcome to Student Management System");
        IO.println("=====================================");
        initMethod();
    }
    public void continueOrExit() {
        //Scanner scanner = new Scanner(System.in);
        //System.out.println("========================================");
        System.out.println("Press 1 for Continue \nPress 0 for Exit");
        int status = scanner.nextInt();
        if (status == 1) {
            initMethod();
        } else {
            IO.println("Thank you for using the Student Management System. Goodbye!");
            scanner.close();
            System.exit(0);
        }
    }

    private static void initMethod() {
        Thread thread = new Thread(() -> {
            try {
                studentDetails = fileManager.loadStudentData(); // Load student data
            } catch (Exception e) {
                System.out.println("Error loading student data: " + e.getMessage());
            }    
        });
        thread.start();

        IO.println("Please select a service by number:");
        IO.println("=====================================");
        IO.println("1. Add Student");
        IO.println("2. Remove Student");
        IO.println("3. Update Student");
        IO.println("4. Display All Students");
        IO.println("5. Search Student by ID");
        IO.println("0. Exit");
        IO.println("=====================================");
        //Scanner scanner = new Scanner(System.in);
        int serviceID = 0;
        
        try {
            serviceID = Integer.parseInt(scanner.nextLine());
            thread.join();
        } catch(NumberFormatException e) {
            IO.println("Oops! Invalid number format. Please enter a valid integer.");
            initMethod();
            return;
        }
         catch (InputMismatchException ex) {
            IO.println("Oops! Invalid input. Please enter a valid integer.");
            initMethod();
            //scanner.close();
            return;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Data loading student data");
        }

        Inputs inputs = new StudentManagement();
        inputs.askService(serviceID);//ask service
        //scanner.close();
    }

    public void askStudentData() {
        //Scanner scanner = new Scanner(System.in);
        //String studentId = readStudentData("Enter Student ID:", scanner);
        long studentID = 1;
        if (!studentDetails.isEmpty()) {
            studentID = studentDetails.get(studentDetails.size() - 1).getStudentId() + 1;
        }
        String name = readStudentData("Enter Student Name:", scanner);
        int age = readStudentAge("Enter Student Age:", scanner);
        String course = readStudentData("Enter Student Course:", scanner);
        String mobileNo = readStudentMobile("Enter Student Mobile Number:", scanner);
        double gpa = readStudentGrade("Enter Student GPA:", scanner);
        Student student = new Student(studentID, name, age, course, mobileNo, gpa);
        addStudent(student);

    }
    @Override
    public long readAndVerifyStudentID(String question, Scanner scanner) {
        while (true) {
            IO.println(question);
            String input = scanner.nextLine();
            if (!input.trim().isEmpty()) {
                return Long.parseLong(input);
            } else {
                IO.println("Invalid input. Please try again.");
            }
        }
    }
    @Override
    public String readStudentData(String question, Scanner scanner) {
        while (true) {
            IO.println(question);
            String input = scanner.nextLine();
            if (!input.trim().isEmpty()) {
                return input;
            } else if (question.contains("Mobile Number") && input.trim().length() != 10) {
                IO.println("Invalid Mobile Number. Please try again.");
            } else {
                IO.println("Invalid input. Please try again.");
            }
        }
    }
    @Override
    public String readStudentMobile(String question, Scanner scanner) {
        while (true) {
            IO.println(question);
            String input = scanner.nextLine();
            if (!input.trim().isEmpty() && input.trim().length() == 10) {
                return input;
            } else {
                IO.println("Invalid Mobile Number. Please try again.");
            }
        }
    }
    @Override
    public int readStudentAge(String question, Scanner scanner) {
        while (true) {
            IO.println(question);
            String input = scanner.nextLine();
            try {
                int age = Integer.parseInt(input);
                return age;
            } catch (NumberFormatException e) {
                IO.println("Invalid input. Please enter a valid integer for age.");
            }
        }
    }
    @Override
    public double readStudentGrade(String question, Scanner scanner) {
        while(true) {
            IO.println(question);
            String input = scanner.nextLine();
            try {
                double gpa = Double.parseDouble(input);
                if (gpa < 0 || gpa > 10) {
                    IO.println("Invalid input. Please enter a valid number for GPA.");    
                } else {
                    return gpa;
                }
            } catch (NumberFormatException e) {
                IO.println("Invalid input. Please enter a valid number for GPA.");
            }
        }
    }

    @Override
    public void addStudent(Student student) {
        studentDetails.add(student);
        fileManager.saveStudentData(student.toCSVString());
        IO.println(student.getName() +" added successfully ); ");
        searchStudentById(student.getStudentId());
        //initMethod();
        //continueOrExit();
    }

    @Override
    public void removeStudent(long studentId) {
        // Implementation for removing a student
        studentDetails = fileManager.loadStudentData();

        int index = -1;
        for (int i = 0; i < studentDetails.size(); i++) {
            if (studentDetails.get(i).getStudentId() == studentId) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            var name = studentDetails.get(index).getName();
            studentDetails.remove(index);
            fileManager.updateStudentData(studentDetails);
            IO.println("Student Name : "+ name + " with ID : " + studentId + " removed successfully.");
            IO.println("--------------------------------");
        } else {
            IO.println("Student with ID " + studentId + " not found.");
            IO.println("--------------------------------");
        }
        //initMethod();
        continueOrExit();
    }

    @Override
    public Student getStudent(long studentId) {
        studentDetails = fileManager.loadStudentData();
        return studentDetails.stream()
            .filter(studetent -> studetent.getStudentId() == studentId)
            .findFirst().orElse(null);
    }

    private void loadDataFromFile() {
        
    }

    @Override
    public void updateStudent() {
        studentDetails = fileManager.loadStudentData();
        
        //Scanner scanner = new Scanner(System.in);
        long studentId = readAndVerifyStudentID("Enter Student ID to Update:", scanner);
        int index = -1;
        for (int i = 0; i < studentDetails.size(); i++) {
            if (studentDetails.get(i).getStudentId() == studentId) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            IO.println("Student with ID " + studentId + " not found.");
            initMethod();
            return;
        }

        String name = readStudentData("Enter Student Name:", scanner);

        int age = readStudentAge("Enter Student Age:", scanner);

        String course = readStudentData("Enter Student Course:", scanner);

        String mobileNo = readStudentMobile("Enter Student Mobile Number:", scanner);
        
        double gpa = readStudentGrade("Enter Student GPA:", scanner);
        
        Student updatedStudent = new Student(studentId, name, age, course, mobileNo, gpa);
        studentDetails.set(index, updatedStudent);
        fileManager.updateStudentData(studentDetails);
        IO.println("--------------------------------");
        continueOrExit();
        //initMethod();
    }

    @Override
    public void displayAllStudents() {
        fileManager.loadStudentData();
        studentDetails = fileManager.loadStudentData();

        IO.println("Student Information:");
        IO.println("================================================================================================================");
        
        if (studentDetails.isEmpty()) {
            IO.println("No students found.");
        } else {
            for (int i = 0; i < studentDetails.size(); i++) {
                IO.println(studentDetails.get(i).toDisplay(i));
            }
        }
        IO.println("================================================================================================================");
        IO.println("Total Students: " + studentDetails.size());
        IO.println("================================================================================================================");
        continueOrExit();
    }

    @Override
    public void askService(int serviceId) {
        //Scanner scanner = new Scanner(System.in);
        switch (serviceId) {
            case 1:
                askStudentData();
                break;
            case 2:
                long studentId = readAndVerifyStudentID("Enter Student ID to remove:", scanner);
                removeStudent(studentId);
                break;
            case 3:
                updateStudent(); 
                break;
            case 4:
                displayAllStudents();
                break;
            case 5:
                var stdID = readAndVerifyStudentID("Enter Student ID to search:", scanner);
                Student student = getStudent(stdID);
                searchStudentById(stdID);
                break;
            case 0:
                IO.println("Thank you for using the Student Management System. Goodbye!");
                System.exit(0);
                break;
            default:
                IO.println("Invalid Service, please select a valid service.");
                break;
            
        }
    }

    public void searchStudentById(long stdID) {
        while(true) {
            Student student = getStudent(stdID);
            IO.println("Student Information : ");
            IO.println("================================================================================================================");

            if (student != null) {
                IO.println(student.toDisplay(0));
            } else {
                IO.println("Student not found.");
            }
            IO.println("================================================================================================================");
            continueOrExit();
            break;
        }
    }
}
