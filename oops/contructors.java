class student{
    String name;
    int age;
    double cgpa;

    student(String n , int a , double c){
        name=n;
        age=a;
        cgpa=c;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(cgpa);

    }
}

public class contructors {
    public static void main(String[] args){
    student s1= new student("pranay" , 21,9.1);
    student s2=new student("rahul",20,8.44);

    s1.display();
    s2.display();

    
}}
