package com.example;

public class App {
    public static String grade(int marks) {
        if (marks >= 90) return "A";
        if (marks >= 75) return "B";
        if (marks >= 60) return "C";
        if (marks >= 40) return "D";
        return "F";
    }

    public static void main(String[] args) {
        System.out.println("Grade for 85 marks: " + grade(85));
    }
}