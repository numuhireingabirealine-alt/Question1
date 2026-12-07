/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.projects1;

/**
 *
 * @author PC
 */
class Student {
    public String name;
    public int age;
}

public class projects1 {
    public static void main(String[] args) {

        Student student1 = new Student();

        student1.name = "Aline";
        student1.age = 20;

        System.out.println("Name: " + student1.name);
        System.out.println("Age: " + student1.age);
    }
}
