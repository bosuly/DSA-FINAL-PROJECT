/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studrecord;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Stack;

/**
 *
 * @author USER
 */
public class Studrecord {

    /**
     * @param args the command line arguments
     */
    
         static ArrayList<Student> students = new ArrayList<>();
    static HashMap<Integer, Student> studentMap = new HashMap<>();
    static Stack<String> history = new Stack<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== STUDENT RECORD MANAGEMENT SYSTEM =====");
            System.out.println("1. ADD STUDENT");
            System.out.println("2. VIEW ALL STUDENTS");
            System.out.println("3. SEARCH STUDENT");
            System.out.println("4. SORT STUDENTS");
            System.out.println("5. DELETE STUDENT");
            System.out.println("6. VIEW ACTION HISTORY");
            System.out.println("7. EXIT");
            System.out.print("ENTER CHOICE: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> displayStudents();
                case 3 -> searchStudent();
                case 4 -> sortStudents();
                case 5 -> deleteStudent();
                case 6 -> viewHistory();
                case 7 -> System.out.println("EXITING PROGRAM...");
                default -> System.out.println("INVALID CHOICE!");
            }

        } while (choice != 7);
    }

    // ADD STUDENT
   static void addStudent() {
    try {
        System.out.print("ENTER ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (studentMap.containsKey(id)) {
            System.out.println("STUDENT ID ALREADY EXISTS!");
            return;
        }

        System.out.print("ENTER FIRST NAME: ");
        String firstName = sc.nextLine();

        System.out.print("ENTER LAST NAME: ");
        String lastName = sc.nextLine();

        try {
            System.out.print("ENTER GRADE: ");
            double grade = sc.nextDouble();

            Student s = new Student(id, firstName, lastName, grade);
            students.add(s);
            studentMap.put(id, s);
            history.push("ADDED STUDENT ID " + id);

            System.out.println("STUDENT ADDED SUCCESSFULLY!");

        } catch (Exception e) {
            System.out.println("INVALID GRADE INPUT. RETURNING TO MAIN MENU.");
            sc.nextLine();
        }

    } catch (Exception e) {
        System.out.println("INVALID ID INPUT. RETURNING TO MAIN MENU.");
        sc.nextLine();
    }
}

    // DISPLAY STUDENTS
    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("NO STUDENT RECORDS FOUND.");
            return;
        }

        System.out.println("\n--- STUDENT RECORDS ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // SEARCH STUDENT
    static void searchStudent() {
        System.out.println("\nSEARCH STUDENT BY:");
        System.out.println("1. ID");
        System.out.println("2. FIRST NAME");
        System.out.println("3. LAST NAME");
        System.out.println("4. GRADE");
        System.out.print("ENTER CHOICE: ");

        int option = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        switch (option) {

            case 1 -> {
                System.out.print("ENTER STUDENT ID: ");
                int id = sc.nextInt();

                if (studentMap.containsKey(id)) {
                    System.out.println("STUDENT FOUND:");
                    System.out.println(studentMap.get(id));
                } else {
                    System.out.println("STUDENT NOT FOUND.");
                }
            }

            case 2 -> {
                System.out.print("ENTER FIRST NAME: ");
                String fname = sc.nextLine();

                for (Student s : students) {
                    if (s.firstName.equalsIgnoreCase(fname)) {
                        System.out.println(s);
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("NO STUDENT FOUND WITH THAT FIRST NAME.");
                }
            }

            case 3 -> {
                System.out.print("ENTER LAST NAME: ");
                String lname = sc.nextLine();

                for (Student s : students) {
                    if (s.lastName.equalsIgnoreCase(lname)) {
                        System.out.println(s);
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("NO STUDENT FOUND WITH THAT LAST NAME.");
                }
            }

            case 4 -> {
                System.out.print("ENTER GRADE: ");
                double grade = sc.nextDouble();

                for (Student s : students) {
                    if (s.grade == grade) {
                        System.out.println(s);
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("NO STUDENT FOUND WITH THAT GRADE.");
                }
            }

            default -> System.out.println("INVALID SEARCH OPTION.");
        }
    }

    // SORT STUDENTS
    static void sortStudents() {
            if (students.isEmpty()) {
        System.out.println("NO STUDENTS TO SORT.");
        return;
    }

    System.out.println("\nSORT STUDENTS BY:");
    System.out.println("1. ID");
    System.out.println("2. FIRST NAME (ALPHABETICAL)");
    System.out.println("3. LAST NAME (ALPHABETICAL)");
    System.out.println("4. GRADE");
    System.out.print("ENTER CHOICE: ");

    int option = sc.nextInt();

    switch (option) {

        case 1 -> {
            Collections.sort(students, Comparator.comparingInt(s -> s.id));
            history.push("SORTED STUDENTS BY ID");
            System.out.println("STUDENTS SORTED BY ID.");
        }

        case 2 -> {
            Collections.sort(students,
                    Comparator.comparing(s -> s.firstName.toUpperCase()));
            history.push("SORTED STUDENTS BY FIRST NAME");
            System.out.println("STUDENTS SORTED BY FIRST NAME.");
        }

        case 3 -> {
            Collections.sort(students,
                    Comparator.comparing(s -> s.lastName.toUpperCase()));
            history.push("SORTED STUDENTS BY LAST NAME");
            System.out.println("STUDENTS SORTED BY LAST NAME.");
        }

        case 4 -> {
            Collections.sort(students, Comparator.comparingDouble(s -> s.grade));
            history.push("SORTED STUDENTS BY GRADE");
            System.out.println("STUDENTS SORTED BY GRADE.");
        }

        default -> System.out.println("INVALID SORT OPTION.");
    }
}

    // DELETE STUDENT
    static void deleteStudent() {
        System.out.print("ENTER STUDENT ID TO DELETE: ");
        int id = sc.nextInt();

        Student s = studentMap.get(id);
        if (s != null) {
            students.remove(s);
            studentMap.remove(id);
            history.push(("DELETED STUDENT ID " + id).toUpperCase());
            System.out.println("STUDENT DELETED SUCCESSFULLY.");
        } else {
            System.out.println("STUDENT NOT FOUND.");
        }
    }

    // VIEW HISTORY
    static void viewHistory() {
        if (history.isEmpty()) {
            System.out.println("NO ACTIONS RECORDED.");
            return;
        }

        System.out.println("\n--- ACTION HISTORY ---");
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }
    }
}

// STUDENT CLASS (SAME FILE)
class Student {
    int id;
    String firstName;
    String lastName;
    double grade;

    Student(int id, String firstName, String lastName, double grade) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return ("ID: " + id +
                " | NAME: " + firstName + " " + lastName +
                " | GRADE: " + grade).toUpperCase();
    }
}