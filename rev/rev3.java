import java.util.ArrayList;

public class rev3 {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);

        System.out.println(list);

        list.remove(1);   // Removes 20     we can only remove index in list not the element directly like in hashset 

        list.add(30);
        list.add(40);

        System.out.println(list.get(2)); // to print the value we need to get the index first to print the value 

        for (int i = 0; i < list.size(); i++) {
            if (list.contains(20)) {
                System.out.println("idk");
            } else {
                System.out.println("idk again");
            }
        }
    }
}