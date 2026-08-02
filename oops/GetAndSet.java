class Student {

    private String name;
    private int age;

    void setName(String name) {
        this.name = name;
    }

    void setAge(int age) {
        if (age >= 0) {                      // this is encapsulation of data where we use get and set functions to make the data private and acannot be modified easily 
            this.age = age;
        } else {
            System.out.println("Invalid age entered") ;
        }
    }

    String getName() {
        return name;
    }

    int getAge() {
        return age;
    }
}

public class GetAndSet {

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.setName("Pranay");
        s1.setAge(-200);

        System.out.println(s1.getName());
        System.out.println(s1.getAge());
    }
}