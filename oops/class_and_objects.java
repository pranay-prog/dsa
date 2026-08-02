
    class student{
        String name;
        int age;
        double cgpa;

        void display(){
            System.out.println(name);
            System.out.println(age);
            System.out.println(cgpa);
        }

    }
    public class class_and_objects {

    public static void main(String[] args){

        student s1 = new student();
        student s2 = new student();

        s1.name="pranay";
        s1.age=21;
        s1.cgpa=9.1;

        s2.name="rahul";
        s2.age=20;
        s2.cgpa=9;

        System.out.println(s1.name + s1.age + s1.cgpa);
        s2.display();
        s1.display();
    }

    }