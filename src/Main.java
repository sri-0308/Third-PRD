
import java.util.*;

public class Main {

    public static void main(String args[]) {
        // FR-01 -->Display the welcome screen

        // FR-02 -->Reading the student details
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("Enter student ID: ");
            String id = sc.next();
            sc.nextLine();
            System.out.println("Enter student name: ");
            String name = sc.nextLine();
            System.out.println("Enter age: ");
            int age = sc.nextInt();
            while (age < 15 || age > 35) {
                System.out.println("Invalid age. Enter a value between 15 and 35.");
                System.out.println("Enter age: ");
                age = sc.nextInt();
            }
            System.out.println("Age accepted.");
            System.out.println("Enter email: ");
            String email = sc.next();
            System.out.println();
            System.out.println();

            System.out.println("Select Course");
            System.out.println("1. BCA");
            System.out.println("2. B.Sc Computer Science");
            System.out.println("3. B.E/B.Tech");
            System.out.println("4. MCA");
            System.out.println("5. Other");
            System.out.println();
            System.out.println();
            System.out.println("Enter course choice: ");
            int courseChoice = sc.nextInt();
            while (courseChoice < 1 || courseChoice > 5) {
                System.out.println("Invalid course choice. Enter a value from 1 to 3");
                System.out.println("Enter course choice: ");
                courseChoice = sc.nextInt();
            }
            String courseName = "";
            double semesterFee = 0;
            switch (courseChoice) {
                case 1:
                    courseName = "BCA";
                    semesterFee = 35000;
                    break;
                case 2:
                    courseName = "B.Sc Computer Science";
                    semesterFee = 30000;
                    break;
                case 3:
                    courseName = "B.E/B.Tech";
                    semesterFee = 50000;
                    break;
                case 4:
                    courseName = "MCA";
                    semesterFee = 45000;
                    break;
                case 5:
                    courseName = "Other";
                    semesterFee = 25000;
                    break;
            }
            System.out.println("Enter semester (1-8): ");
            int semester = sc.nextInt();
            while (semester < 1 || semester > 8) {
                System.out.println("Invalid semester. Enter a value between 1 and 8.");
                System.out.println("Enter semester (1-8): ");
                semester = sc.nextInt();
            }
            sc.nextLine();
            System.out.println("Enter career goal: ");
            String careerGoal = sc.nextLine();
            System.out.println();

            // FR-03 -->Read Subject Marks
            System.out.println("Enter Java marks: ");
            int javaMarks = sc.nextInt();
            while (javaMarks < 0 || javaMarks > 100) {
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
                System.out.println("Enter Java marks: ");
                javaMarks = sc.nextInt();
            }
            System.out.println("Java marks accepted.");
            System.out.println("Enter SQL marks: ");
            int sqlMarks = sc.nextInt();
            while (sqlMarks < 0 || sqlMarks > 100) {
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
                System.out.println("Enter SQL marks: ");
                sqlMarks = sc.nextInt();
            }
            System.out.println("SQL marks accepted.");
            System.out.println("Enter Web Technology marks: ");
            int webTechnologyMarks = sc.nextInt();
            while (webTechnologyMarks < 0 || webTechnologyMarks > 100) {
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
                System.out.println("Enter web Technology marks: ");
                webTechnologyMarks = sc.nextInt();
            }
            System.out.println("Web Technology marks accepted.");
            System.out.println("Enter Aptitude marks: ");
            int aptitudeMarks = sc.nextInt();
            while (aptitudeMarks < 0 || aptitudeMarks > 100) {
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
                System.out.println("Enter Aptitude marks: ");
                aptitudeMarks = sc.nextInt();
            }
            System.out.println("Aptitude marks accepted.");
            System.out.println("Enter communication marks: ");
            int communicationMarks = sc.nextInt();
            while (communicationMarks < 0 || communicationMarks > 100) {
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
                System.out.println("Enter communication marks: ");
                communicationMarks = sc.nextInt();
            }
            System.out.println("Communication marks accepted.");

            // FR-04 --> Calculate total and average
            int totalMarks = javaMarks + sqlMarks + webTechnologyMarks + aptitudeMarks + communicationMarks;
            double percentage = (double) totalMarks / 5;

            // FR-05 -->Determine the Academic Result
            String academicResult = javaMarks >= 35 && sqlMarks >= 35 && webTechnologyMarks >= 35 && aptitudeMarks >= 35
                    && communicationMarks >= 35 && percentage >= 40 ? "PASSED" : "FAILED";

            // FR-06 -->Determine the Grade
            String grade = "";
            if (academicResult.equals("FAILED")) {
                grade = "F";
            } else if (percentage >= 85) {
                grade = "A+";
            } else if (percentage >= 75 && percentage <= 84.99) {
                grade = "A";
            } else if (percentage >= 65 && percentage <= 74.99) {
                grade = "B";
            } else if (percentage >= 50 && percentage <= 64.99) {
                grade = "C";
            } else {
                grade = "D";
            }

            // FR-07 -->Check Attendance
            System.out.println("Enter total classes conducted: ");
            int classesConducted = sc.nextInt();
            while (classesConducted < 1 || classesConducted > 300) {
                System.out.println("Invalid value. Total classes must be between 1 and 300.");
                System.out.println("Enter total classes conducted: ");
                classesConducted = sc.nextInt();
            }
            System.out.println("Enter classes attended: ");
            int classesAttended = sc.nextInt();
            while (classesAttended < 0 || classesAttended > classesConducted) {
                System.out.println("Invalid attendance. Attendance classes cannot exceed " + classesConducted);
                System.out.println("Enter total classes attended: ");
                classesAttended = sc.nextInt();
            }
            double attendancePercentage = ((double) classesAttended / classesConducted) * 100;
            String attendanceStatus = attendancePercentage >= 75 ? "REGULAR" : "SHORTAGE";

            // FR-08 -->Assignment Score processing
            System.out.println("How many assignment scores do you want to enter? ");
            int noofAssignments = sc.nextInt();
            int assignmentCount = 0;
            int assignmentTotal = 0;
            for (int i = 1; i <= noofAssignments; i++) {
                System.out.println("Enter score for assignment " + i + " (0-10, -1 to finish): ");
                int assignmentScore = sc.nextInt();
                if (assignmentScore > 0 && assignmentScore <= 10) {
                    System.out.println("Assignment score accepted.");
                } else if (assignmentScore == -1) {
                    System.out.println("Assignment entry completed early.");
                    break;
                } else {
                    System.out.println("Invalid score. Assignment " + i + " skipped.");
                    continue;
                }
                assignmentTotal = assignmentTotal + assignmentScore;
                assignmentCount = assignmentCount + 1;
            }
            double assignmentAverage;
            if (assignmentCount > 0) {
                assignmentAverage = (double) (assignmentTotal / assignmentCount);
            } else {
                assignmentAverage = 0.00;
            }
            String assignmentStatus = assignmentCount >= 1 && assignmentAverage >= 5 ? "SATISFACTORY"
                    : "NEEDS IMPROVEMENT";

            // FR-09 -->Scholarship Calculation
            int scholarshipPercentage = 0;
            if (academicResult.equals("PASSED") && percentage >= 85 && attendancePercentage >= 85) {
                scholarshipPercentage = 10;
            } else if (academicResult.equals("PASSED") && percentage >= 75 && attendancePercentage >= 75) {
                scholarshipPercentage = 5;
            } else {
                scholarshipPercentage = 0;
            }
            double scholarshipAmount = (double) (semesterFee * scholarshipPercentage) / 100;
            double finalFee = semesterFee - scholarshipAmount;
            System.out.println("Final payable fee: " + finalFee);

            // FR-10 -->fee payment
            System.out.println("Enter amount paid: ");
            double feePaid = sc.nextInt();
            while (feePaid < 0 || feePaid > finalFee) {
                System.out.println("Invalid Fee paid. Enter the fee paid between 0 and " + finalFee);
                System.out.println("Enter amount paid: ");
                feePaid = sc.nextInt();
            }
            double feeBalance = finalFee - feePaid;
            String feeStatus = feeBalance == 0 ? "PAID" : "PENDING";

            // FR-11 -->Final semester clearance
            String finalStatus = academicResult.equals("PASSED") && attendancePercentage >= 75
                    && assignmentStatus.equals("SATISFACTORY") && feeBalance == 0 ? "CLEARED FOR NEXT SEMESTER"
                            : "ACTION REQUIRED";

            // Printing the report
            System.out.println("==================================================");
            System.out.println("                 CAMPUSTRACK");
            System.out.println("==================================================");
            System.out.println("        Simple Student Result Management System");
            System.out.println("--------------------------------------------------");

            System.out.println("Student ID               : " + id);
            System.out.println("Student Name             : " + name);
            System.out.println("Age                      : " + age);
            System.out.println("Email                    : " + email);
            System.out.println("Course                   : " + courseName);
            System.out.println("Semester                 : " + semester);
            System.out.println("Career Goal              : " + careerGoal);
            System.out.println();
            System.out.println("--------------- ACADEMIC SUMMARY -----------------");
            System.out.println("Java Marks               : " + javaMarks);
            System.out.println("SQL Marks                : " + sqlMarks);
            System.out.println("Web Technology Marks     : " + webTechnologyMarks);
            System.out.println("Aptitude Marks           : " + aptitudeMarks);
            System.out.println("Communication Marks      : " + communicationMarks);
            System.out.println("Total Marks              : " + totalMarks + "/500");
            System.out.printf("Percentage               : %.2f%%%n", percentage);
            System.out.println("Academic Result          : " + academicResult);
            System.out.println("Grade                    : " + grade);
            System.out.println();
            System.out.println("--------------- ATTENDANCE SUMMARY ---------------");
            System.out.println("Classes Conducted        : " + classesConducted);
            System.out.println("Classes Attended         : " + classesAttended);
            System.out.printf("Attendance Percentage    : %.2f%%%n", attendancePercentage);
            System.out.println("Attendance Status        : " + attendanceStatus);
            System.out.println();
            System.out.println("--------------- ASSIGNMENT SUMMARY ---------------");
            System.out.println("Valid Assignments        : " + assignmentCount);
            System.out.println("Assignment Total         : " + assignmentTotal);
            System.out.printf("Assignment Average       : %.2f%n", assignmentAverage);
            System.out.println("Assignment Status        : " + assignmentStatus);
            System.out.println();
            System.out.println("------------------ FEE SUMMARY --------------------");
            System.out.printf("Base Semester Fee        : Rs.%.2f%n", semesterFee);
            System.out.println("Scholarship Percentage   : " + scholarshipPercentage);
            System.out.printf("Scholarship Amount       : Rs.%.2f%n", scholarshipAmount);
            System.out.printf("Final Payable Fee        : Rs.%.2f%n", finalFee);
            System.out.printf("Amount Paid              : Rs.%.2f%n", feePaid);
            System.out.printf("Fee Balance              : Rs.%.2f%n", feeBalance);
            System.out.println("Fee Status               : " + feeStatus);
            System.out.println();
            System.out.println("---------------- FINAL STATUS ---------------------");
            System.out.println("Semester Clearance       : " + finalStatus);
            System.out.println();
            // Displaying the failed conditions
            System.out.println("---------------- FAILED CONDITIONS -------------------");
            if (finalStatus.equals("ACTION REQUIRED")) {
                if (javaMarks < 35) {
                    System.out.println("- Java Marks are below 35.");
                }
                if (sqlMarks < 35) {
                    System.out.println("- SQL Marks are below 35.");
                }
                if (webTechnologyMarks < 35) {
                    System.out.println("- Web Technology Marks are below 35.");
                }
                if (aptitudeMarks < 35) {
                    System.out.println("- Aptitude Marks are below 35.");
                }
                if (communicationMarks < 35) {
                    System.out.println("- Communication Marks are below 35.");
                }
                if (percentage < 40) {
                    System.out.println("- Percentage is below 40%");
                }
                if (attendancePercentage < 75) {
                    System.out.println("- Attendance is below 75%.");
                }
                if (assignmentAverage < 5) {
                    System.out.println("- Assignment average is below 5%.");
                }
                if (assignmentCount < 1) {
                    System.out.println("- No valid assignment score was entered.");
                }
                if (feeStatus.equals("PENDING")) {
                    System.out.println("- Semester fee is pending.");
                }
            } else {
                System.out.println("None");
            }
            System.out.println();
            // Displaying the recommendations
            System.out.println("---------------- RECOMMENDATIONS -------------------");
            if (finalStatus.equals("ACTION REQUIRED")) {
                if (javaMarks < 35 || sqlMarks < 35 || webTechnologyMarks < 35 || aptitudeMarks < 35
                        || communicationMarks < 35) {
                    System.out.println("-Revisit the failed subject and complete additional practice.");
                }
                if (percentage < 40) {
                    System.out.println("Improve overall academic performance.");
                }
                if (attendancePercentage < 75) {
                    System.out.println("- Attend classes regularly and clear the attendance shortage.");
                }
                if (assignmentStatus.equals("NEEDS IMPROVEMENT")) {
                    System.out.println("- Complete assignments consistently and maintain an average of at least 5.00.");
                }

                if (feeStatus.equals("PENDING")) {
                    System.out.println("- Pay the pending semester fee before clearance.");
                }
            } else {
                System.out.println("Maintain the current performance in the next semester.");
            }
            System.out.println();
            System.out.println("==================================================");
            System.out.println();

            // FR-14 --> Process another student
            System.out.println("Do you want to process another student? ");
            System.out.println("1. Yes");
            System.out.println("0. No");
            System.out.println("Enter choice: ");
            choice = sc.nextInt();
            while (choice != 1 && choice != 0) {
                System.out.println("Invalid choice. Enter 1 or 0.");
                System.out.println("Enter choice: ");
                choice = sc.nextInt();
            }
        } while (choice == 1);
        System.out.println("Thank you for using CampusTrack.");

    }
}
