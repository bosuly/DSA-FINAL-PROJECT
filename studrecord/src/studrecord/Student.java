/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studrecord;

/**
 *
 * @author USER
 */
public class Student {
    int id;
    String firstName;
    String lastName;
    double grade;

    public Student(int id, String firstName, String lastName, double grade) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Name: " + firstName + " " + lastName +
               " | Grade: " + grade;
    }
}