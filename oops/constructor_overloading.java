class student {

    String name;
    int age;

    student() {
        name = "Unknown";
        age = 0;           //default constructor called no matter what 
    }

    student(String name) {
        this.name = name;         //parameterized constructor 
    }

    student(int age) {
        this.age = age;
    }

    student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}

public class constructor_overloading {
    public static void main(String[] args){
        student s1= new student();
        student s2=new student("pranay");
        student s3=new student(200);

        s1.display();
        s2.display();
        s3.display();
    }


    
}
