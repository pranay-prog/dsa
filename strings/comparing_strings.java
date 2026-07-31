
public class comparing_strings {
    public static void main(String[] args){
        String s1="hello";
        String s2="hello";

        System.out.println(s1==s2);
        System.out.println(s1.equals(s2));
    }
    
}


// == is a comparsion operator which will check for string elements in the string pool 
// .equals() is the function we ares upposed to use when we actually wanna compare two strings 

//== compares memory addresses (references).
//.equals() compares the actual text (content).