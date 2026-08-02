
public class methods {
 
    static void greet(){                                       //static is the callinf fucntion and the name is greet 
        System.out.println("hello pranay ");
    }

    static void practise(String name){
        System.out.println("hello"   + name);
    }
    public static void main(String[] args){

        greet();
        greet();
        practise(" pranay ");
        practise(" rekha ");
        practise(" neelesh ");
        
        
        // instead of writing the same block again and again we implement a method 
    }                 // so that its easy to call it again and again 

}
