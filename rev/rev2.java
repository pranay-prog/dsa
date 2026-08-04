import java.util.HashSet;
public class rev2 {
    public static void main(String[] args){

        HashSet<Integer> set= new HashSet<>();

        set.add(10);
        set.add(100);
        set.add(20);
        System.out.println(set);

        set.remove(100);
        set.add(30);

        System.out.println(set);

        if(set.contains(10)){
            System.out.println(set);
        }
        else{
            System.out.println("not present ");
        }

        System.out.println(set.size());
         for(int i  = 0 ; i<set.size() ; i++){
            if(set.contains(10)){
                System.out.println("AGAIN?");
            }
            else{
                System.out.println("not again");
            }
         }
        


    }
    
}
