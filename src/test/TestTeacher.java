package test;

import model.Teacher;

import java.util.Scanner;

public class TestTeacher {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter your teacher count: ");
        int count = input.nextInt();
        Teacher[] teachers = new Teacher[count];

        for (int i = 0; i < teachers.length; i++) {
            System.out.println("Enter your teacher " + i);
            Teacher teacher = new Teacher();
            System.out.println("Enter your Name: ");
            String name = input.next();
            System.out.println("Enter your Age: ");
            int age = input.nextInt();
            System.out.println("Enter your Address: ");
            String address = input.next();
            System.out.println("Enter your Phone: ");
            String phone = input.next();
            System.out.println("Enter your No: ");
            int no = input.nextInt();

            teachers[i] = teacher;
        }

        for (int i = 0; i < teachers.length; i++) {
                System.out.println(teachers[i].getName());
                System.out.println(teachers[i].getAddress());
                System.out.println(teachers[i].getAge());
                System.out.println(teachers[i].getPhone());
                System.out.println(teachers[i].getNo());
        }
    }
}
