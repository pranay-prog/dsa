import java.util.ArrayList;

public class arraylist {
    public static void main(String[] args) {

        // Create an ArrayList
        ArrayList<Integer> list = new ArrayList<>();

        // Add elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        // Print the ArrayList
        System.out.println(list);

        // Add element at a specific index
        list.add(2, 25);
        System.out.println(list);

        // Get element using index
        System.out.println(list.get(3));

        // Change an element
        list.set(1, 100);
        System.out.println(list);

        // Check if element exists
        System.out.println(list.contains(30));

        // Find index of an element
        System.out.println(list.indexOf(30));

        // Find last occurrence
        list.add(30);
        System.out.println(list.lastIndexOf(30));

        // Remove by index
        list.remove(2);
        System.out.println(list);

        // Remove by value
        list.remove(Integer.valueOf(30));
        System.out.println(list);

        // Size of ArrayList
        System.out.println(list.size());

        // Check if empty
        System.out.println(list.isEmpty());

        // Iterate using for-each loop
        for (int num : list) {
            System.out.println(num);
        }

        // Iterate using normal for loop
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        // Clear all elements
        list.clear();

        // Check if empty after clearing
        System.out.println(list.isEmpty());
    }
}