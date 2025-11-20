package test;

import model.Course;

import java.util.Scanner;

public class TestCourse {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter your course number: ");
        int count = input.nextInt();
        Course[] courses = new Course[count];

        for (int i = 0; i < courses.length; i++) {
            System.out.println("Enter your course " + i);
            Course course = new Course();
            System.out.print("Enter your Name: ");
            String name = input.next();
            System.out.print("Enter your Type: ");
            String type = input.next();
            System.out.print("Enter your Size: ");
            int size = input.nextInt();
            System.out.print("Enter your Age: ");
            int age = input.nextInt();

            courses[i] = course;
        }

        for (int i = 0; i < courses.length; i++) {
            System.out.println(courses[i].getName());
            System.out.println(courses[i].getType());
            System.out.println(courses[i].getSize());
            System.out.println(courses[i].getAge());
        }
    }
}
