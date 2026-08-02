
public class return_type {

    static int add(int a, int b){    // here instead of void we use int so that we can return the value directly instead of doing it ourselfs 
        return a+b;
    }
    static String name(){
        return "pranay_jain";
    }
    public static void main(String[] args){

        System.out.println(add(10,40));
        System.out.println(name());
    }
}
