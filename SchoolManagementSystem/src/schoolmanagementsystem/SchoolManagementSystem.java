package schoolmanagementsystem;

import java.util.Scanner;

class Students {
    private String Name;
    private int age;
    private int IDNo;
    private int Class;
    public Scanner Data = new Scanner(System.in);
    
    protected int StudentsNo = 0;
    protected String[][] StudentData = new String[50][4];

    public Students() {
        String[][] initial = {
            {"RoyRoberts", "16", "1688", "12"},
            {"AlexKimani", "18", "1705", "14"},
            {"SarahMwangi", "15", "1662", "10"},
            {"JamesOchieng", "20", "1738", "17"},
            {"GraceAchieng", "16", "1682", "11"},
            {"DavidKiptoo", "23", "1762", "19"},
            {"MercyWanjiku", "13", "1650", "8"},
            {"BrianOtieno", "19", "1720", "15"},
            {"FaithNjoroge", "17", "1695", "12"},
            {"KevinMaina", "21", "1745", "18"},
            {"EstherWambui", "14", "1668", "9"}
        };

        for (int i = 0; i < initial.length; i++) {
            StudentData[i] = initial[i];
        }
        StudentsNo = initial.length;  // important!
    }

    protected void EnterStudentDetails() {
        System.out.println("\nEnter Student Details:");
        System.out.print("\tStudent Name: ");
        Name = Data.nextLine();

        System.out.print("\tStudent Age: ");
        age = Data.nextInt();
        Data.nextLine();  // FIX: consume newline

        System.out.print("\tStudent ID: ");
        IDNo = Data.nextInt();
        Data.nextLine();

        System.out.print("\tStudent Grade/Class: ");
        Class = Data.nextInt();
        Data.nextLine();

        if (StudentsNo >= 50) {
            System.out.println("Maximum students reached (50)!");
            return;
        }

        StudentData[StudentsNo][0] = Name;
        StudentData[StudentsNo][1] = String.valueOf(age);
        StudentData[StudentsNo][2] = String.valueOf(IDNo);
        StudentData[StudentsNo][3] = String.valueOf(Class);

        StudentsNo++;
        System.out.println("Student added.\n");
    }

    protected void DisplayStudentData() {
        if (StudentsNo == 0) {
            System.out.println("No students yet.\n");
            return;
        }
        System.out.println("\nStudents:");
        for (int i = 0; i < StudentsNo; i++) {
            System.out.printf(" Name: %-15s Age: %2s  ID: %5s  Class: %s\n",
                    StudentData[i][0], StudentData[i][1], StudentData[i][2], StudentData[i][3]);
        }
        System.out.println();
    }

    public void searchdata(int searchID) {
        String search = String.valueOf(searchID);
        boolean found = false;

        for (int i = 0; i < StudentsNo; i++) {
            if (StudentData[i][2] != null && StudentData[i][2].equals(search)) {
                System.out.println("Student Found:");
                System.out.printf(" Name : %s\n", StudentData[i][0]);
                System.out.printf(" Age  : %s\n", StudentData[i][1]);
                System.out.printf(" ID   : %s\n", StudentData[i][2]);
                System.out.printf(" Class: %s\n", StudentData[i][3]);
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No student with ID " + searchID + "\n");
        }
    }
}

class Courses {
    public String CourseName;
    public String CourseIDNo;
    public String TeacherTeaching;
    private Scanner Data = new Scanner(System.in);

    protected void AddCourse() {
        System.out.println("\nEnter Course Details:");
        System.out.print("\tCourse Name: ");
        CourseName = Data.nextLine();

        System.out.print("\tCourse IDNo: ");
        CourseIDNo = Data.nextLine();

        System.out.print("\tTeacher Teaching: ");
        TeacherTeaching = Data.nextLine();

        System.out.println("Course added (in-memory only for now).\n");
    }
}

class Teachers {
    public String TeachersName;
    public String teacherId;
    public String CoursesTeaching;

    private String[][] TeachersDetails = new String[50][3];
    private int TeachersCount = 0;

    public Teachers() {
        String[][] initial = {
            {"Mr Kevin", "TH104", "Maths"}
        };
        for (int i = 0; i < initial.length; i++) {
            TeachersDetails[i] = initial[i];
        }
        TeachersCount = initial.length;
    }

    public void searchdata(String searchId) {
        boolean found = false;
        for (int i = 0; i < TeachersCount; i++) {
            if (TeachersDetails[i][1] != null && TeachersDetails[i][1].equals(searchId)) {
                System.out.println("Teacher Found:");
                System.out.printf(" Name          : %s\n", TeachersDetails[i][0]);
                System.out.printf(" Teacher ID    : %s\n", TeachersDetails[i][1]);
                System.out.printf(" Course Teaching: %s\n", TeachersDetails[i][2]);
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No teacher found with ID: " + searchId + "\n");
        }
    }
}

public class SchoolManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Students studentManager = new Students();
        Teachers teacherManager = new Teachers();

        while (true) {
            System.out.println("=== School Management System ===");
            System.out.println("1. Add New Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Search Teacher by ID");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
            } catch (Exception e) {
                System.out.println("Invalid input.\n");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    studentManager.EnterStudentDetails();
                    break;
                case 2:
                    studentManager.DisplayStudentData();
                    break;
                case 3:
                    System.out.print("Enter Student ID: ");
                    try {
                        int id = sc.nextInt();
                        sc.nextLine();
                        studentManager.searchdata(id);
                    } catch (Exception e) {
                        System.out.println("Invalid ID.\n");
                        sc.nextLine();
                    }
                    break;
                case 4:
                    System.out.print("Enter Teacher ID: ");
                    String teacherId = sc.nextLine().trim();
                    teacherManager.searchdata(teacherId);
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.\n");
            }
        }
    }
}