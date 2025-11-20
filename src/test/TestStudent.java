package test;

import model.Student;

import java.util.Scanner;

public class TestStudent {

    public static void main(String[] args) {
//
//        Student student1 = new Student();
//        student1.setName("ali");
//        student1.setAge(16);
//        student1.setId(12);
//        student1.setStudentnumber(14);
//
//       System.out.println(student1.getName());
//       System.out.println(student1.getAge());
//       System.out.println(student1.getId());
//       System.out.println(student1.getStudentnumber());
//
//        student1.book();
//       student1.pen();

        Scanner input = new Scanner(System.in);
        System.out.print("Enter your student count: ");
        int count = input.nextInt();
        Student[] students = new Student[count];


        for (int i = 0; i < students.length; i++) {
            System.out.println("Enter your student " + i);
            Student student = new Student();
            System.out.print("Enter your name: ");
            student.setName(input.next());
            System.out.print("Enter your Studentnumber: ");
            student.setNo(input.nextInt());
            System.out.print("Enter your Phone: ");
            student.setPhone(input.nextInt());
            System.out.print("Enter your Id: ");
            student.setId(input.nextInt());

            students[i] = student;
        }

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i].getId());
            System.out.println(students[i].getName());
            System.out.println(students[i].getNo());
            System.out.println(students[i].getPhone());
        }
    }
}
