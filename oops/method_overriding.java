
class person{

    void introduce(){
        System.out.println("i am a person");
    }
}

class student extends person{
    @Override
    void introduce(){
        System.out.println("i am a student");
    }
}

class teacher extends person{
    @Override
    void introduce(){
        System.out.println("i am a teacher");
    }
}
public class method_overriding {
    public static void main(String[] args){

        teacher t = new teacher();
        student s = new student();
        person p = new person();

        s.introduce();
        t.introduce();
        p.introduce();
    }

    
}
