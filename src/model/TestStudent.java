package model;

public class TestStudent {

    public static void main(String[] args) {

        Student student1 = new Student();
        student1.setName("ali");
        student1.setAge(16);
        student1.setId(12);
        student1.setStudentnumber(14);

        System.out.println(student1.getName());
        System.out.println(student1.getAge());
        System.out.println(student1.getId());
        System.out.println(student1.getStudentnumber());

        student1.book();
        student1.pen();
    }
}
