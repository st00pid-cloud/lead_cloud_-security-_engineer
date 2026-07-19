package com.school.basics;

public class Exercise10 {
    static String schoolName = "Greenfield Academy";
    static String semester = "1st Semester, 2025-2026";
    static char passingGrade = 'D';

    static void main(String[]args){
        String studentName = "Justine Macario";
        int studentID = 20240001;
        double mathGrade = 89.5;
        double scienceGrade = 92.0;
        double englishGrade = 85.75;
        double average = ((mathGrade + scienceGrade + englishGrade)/3);
        char finalGrade = 'B';
        boolean passed = true;


        //report-card
        System.out.println("=============================");
        System.out.println("       REPORT CARD           ");
        System.out.println("=============================\n");

        //school-and-semester
        System.out.println("School: " + schoolName);
        System.out.println("Semester: " + semester + "\n");
        //student-info
        System.out.println("Student: " + studentName);
        System.out.println("ID: " + studentID);

        //grades-info
        System.out.println("Math: " + mathGrade);
        System.out.println("Science: " + scienceGrade);
        System.out.println("English: " + englishGrade + "\n" );
        //average-grade
        System.out.printf("Average: " + "%.2f", average);
        System.out.println(" ");
        System.out.println("Grade: " + finalGrade );
        System.out.println("Passed: " + passed);
        System.out.println("=============================");
    }
}
