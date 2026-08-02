class Person {

    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPerson() {
        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
    }
}

class Student extends Person {

    double cgpa;

    Student(String name, int age, double cgpa) {
        super(name, age);                                   // it is used to acess the constructors of the parent class (super=parent class)
                                                          // this means the current or the child class is being accessed 
        this.cgpa = cgpa;
    }

    void displayStudent() {
        displayPerson();              // Parent method
        System.out.println("CGPA : " + cgpa);
    }
}

public class superkeyword {

    public static void main(String[] args) {

        Student s1 = new Student("Pranay", 21, 9.99);

        s1.displayStudent();
    }
}