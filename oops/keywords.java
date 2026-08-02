

class student{
    String name;
    int age;

    student(String name,int age){
        this.name=name;
        this.age=age;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
}
public class keywords{
    public static void main(String[] args){

        student s1=new student("pranay" , 21);
        student s2=new student("rahul",22);

        s1.display();
        s2.display();
    }

}