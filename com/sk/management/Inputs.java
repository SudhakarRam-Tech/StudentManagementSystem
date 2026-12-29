package com.sk.management;

import java.util.Scanner;

public interface Inputs {
    public void askService(int serviceId);
    public double readStudentGrade(String question, Scanner scanner);
    public String readStudentMobile(String question, Scanner scanner);
    public String readStudentData(String question, Scanner scanner);
    public int readStudentAge(String question, Scanner scanner);
    public long readAndVerifyStudentID(String question, Scanner scanner);
}
