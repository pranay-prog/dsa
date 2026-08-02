class Person {

    String name;
    int age;

    // Default constructor
    Person() {
        System.out.println("Person Constructor");
    }

    void displayPerson() {
        System.out.println(name);
        System.out.println(age);
    }
}

class Student extends Person {

    double cgpa;

    Student() {
        System.out.println("Student Constructor");
    }

    void displayStudent() {
        displayPerson();
        System.out.println(cgpa);
    }
}

public class Inheritance {

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.name = "Pranay";
        s1.age = 21;
        s1.cgpa = 9.2;

        s1.displayStudent();
    }
}