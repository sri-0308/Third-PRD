
import java.util.*;

public class Main {

    public static void main(String args[]) {
        //FR-01  -->Display the welcome screen

        //FR-02 -->Reading the student details
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student ID: ");
        String id = sc.next();
        sc.nextLine();
        System.out.println("Enter student name: ");
        String name = sc.nextLine();
        System.out.println("Enter age: ");
        int age = sc.nextInt();
        while (age < 16 || age > 30) {
            System.out.println("Invalid age. Enter a value between 16 and 30.");
            System.out.println("Enter age: ");
            age = sc.nextInt();
        }
        System.out.println();
        System.out.println();

        //FR-03
        System.out.println("Select Course");
        System.out.println("1. BCA");
        System.out.println("2. B.Sc Computer Science");
        System.out.println("3. B.E/B.Tech");
        System.out.println();
        System.out.println();
        System.out.println("Enter course choice: ");
        int courseChoice = sc.nextInt();
        while (courseChoice < 1 || courseChoice > 3) {
            System.out.println("Invalid course choice. Enter a value from 1 to 3");
            System.out.println("Enter course choice: ");
            courseChoice = sc.nextInt();
        }
        String courseName = "";
        double semesterFee = 0;
        switch (courseChoice) {
            case 1:
                courseName = "BCA";
                semesterFee = 30000;
                break;
            case 2:
                courseName = "B.Sc Computer Science";
                semesterFee = 35000;
                break;
            case 3:
                courseName = "B.E/B.Tech";
                semesterFee = 50000;
                break;
        }
        //FR-04 -->Read Subject Marks
        System.out.println("Enter Java marks: ");
        int javaMarks = sc.nextInt();
        while (javaMarks < 0 || javaMarks > 100) {
            System.out.println("Invalid marks. Enter a value between 0 and 100.");
            System.out.println("Enter Java marks: ");
            javaMarks = sc.nextInt();
        }
        System.out.println("Enter SQL marks: ");
        int sqlMarks = sc.nextInt();
        while (sqlMarks < 0 || sqlMarks > 100) {
            System.out.println("Invalid marks. Enter a value between 0 and 100.");
            System.out.println("Enter SQL marks: ");
            sqlMarks = sc.nextInt();
        }
        System.out.println("Enter Aptitude marks: ");
        int aptitudeMarks = sc.nextInt();
        while (aptitudeMarks < 0 || aptitudeMarks > 100) {
            System.out.println("Invalid marks. Enter a value between 0 and 100.");
            System.out.println("Enter Aptitude marks: ");
            aptitudeMarks = sc.nextInt();
        }

        //FR-05 --> Calculate total and average
        int totalMarks = javaMarks + sqlMarks + aptitudeMarks;
        double average = totalMarks / 3.0;

        //FR-06 -->Determine the Academic Result
        String academicResult = javaMarks >= 35 && sqlMarks >= 35 && aptitudeMarks >= 35 ? "PASSED" : "FAILED";

        //FR-07 -->Determine the Grade
        char grade = ' ';
        if (academicResult.equals("FAILED")) {
            grade = 'F';
        } else if (average >= 75) {
            grade = 'A';
        } else if (average >= 60 && average <= 74.99) {
            grade = 'B';
        } else if (average >= 50 && average <= 59.99) {
            grade = 'C';
        } else {
            grade = 'D';
        }

        //FR-08 -->Check Attendance
        System.out.println("Enter attendance percentage: ");
        double attendancePercentage = sc.nextDouble();
        while (attendancePercentage < 0 || attendancePercentage > 100) {
            System.out.println("Invalid attendance percentage. Enter a value between 0 and 100");
            System.out.println("Enter attendance percentage: ");
            attendancePercentage = sc.nextDouble();
        }
        String attendanceStatus = attendancePercentage >= 75 ? "SUFFICIENT" : "SHORTAGE";

        //FR-09 -->Calculate the fee balance
        System.out.println("Enter fee paid: ");
        double feePaid = sc.nextInt();
        while (feePaid < 0 || feePaid > semesterFee) {
            System.out.println("Invalid Fee paid. Enter the fee paid between 0 and " + semesterFee);
            System.out.println("Enter fee paid: ");
            feePaid = sc.nextInt();
        }
        double feeBalance = semesterFee - feePaid;
        String feeStatus = feeBalance == 0 ? "CLEARED" : "PENDING";

        //FR-10 -->Final semester status
        String finalStatus = academicResult.equals("PASSED") && attendancePercentage >= 75 && feeBalance == 0 ? "SEMESTER CLEARED" : "SEMESTER NOT CLEARED";

        //Printing the report 
        System.out.println("==================================================");
        System.out.println("                 CAMPUSTRACK");
        System.out.println("==================================================");
        System.out.println("        Simple Student Result Management System");
        System.out.println("--------------------------------------------------");

        System.out.println("Student ID          : " + id);
        System.out.println("Student Name        : " + name);
        System.out.println("Student Age         : " + age);
        System.out.println("Student Course      : " + courseName);
        System.out.println();
        System.out.println("--------------- ACADEMIC DETAILS -----------------");
        System.out.println("Java Marks          : " + javaMarks);
        System.out.println("SQL Marks           : " + sqlMarks);
        System.out.println("Aptitude Marks      : " + aptitudeMarks);
        System.out.println("Total Marks         : " + totalMarks + "/300");
        System.out.printf("Average             : %.2f%n", average);
        System.out.println("Academic Result     : " + academicResult);
        System.out.println("Grade               : " + grade);
        System.out.println();
        System.out.println("--------------- ATTENDANCE DETAILS ---------------");
        System.out.printf("Attendance          : %.2f%%%n", attendancePercentage);
        System.out.println("Attendance Status   : " + attendanceStatus);
        System.out.println();
        System.out.println("------------------ FEE DETAILS --------------------");
        System.out.printf("Semester Fee        : Rs.%.2f%n", semesterFee);
        System.out.printf("Fee Paid            : Rs.%.2f%n", feePaid);
        System.out.printf("Fee Balance         : Rs.%.2f%n", feeBalance);
        System.out.println("Fee Status          : " + feeStatus);
        System.out.println();
        System.out.println("---------------- FINAL STATUS ---------------------");
        System.out.println("Semester Status     : " + finalStatus);
        System.out.println();

        //FR-11 -->Displaying exact reasons
        if (finalStatus.equals("SEMESTER NOT CLEARED")) {
            System.out.println("Reasons:");
            if (javaMarks < 35) {
                System.out.println("- Java Marks are below 35.");
            }
            if (javaMarks < 35) {
                System.out.println("- Java Marks are below 35.");
            }
            if (sqlMarks < 35) {
                System.out.println("- SQL Marks are below 35.");
            }
            if (aptitudeMarks < 35) {
                System.out.println("- Aptitude Marks are below 35.");
            }
            if (attendancePercentage < 75) {
                System.out.println("- Attendance is below 75%.");
            }
            if (feeStatus.equals("PENDING")) {
                System.out.println("- Semester fee is pending.");
            }
        }
        System.out.println("==================================================");

    }
}
