import java.util.HashSet;

public class hashsetexample {
    public static void main(String[] args) {

        // Create a HashSet
        HashSet<Integer> set = new HashSet<>();

        // Add elements
        set.add(10);
        set.add(20);
        set.add(30);

        // Print the HashSet
        System.out.println(set);

        // Check if an element exists
        System.out.println(set.contains(20)); // true

        // Remove an element
        set.remove(20);

        // Print after removal
        System.out.println(set);

        // Size of the HashSet
        System.out.println(set.size());

        // Check if empty
        System.out.println(set.isEmpty());

        // Iterate through the HashSet
        for (int num : set) {
            System.out.println(num);
        }

        // Clear all elements
        set.clear();

        // Check if empty after clearing
        System.out.println(set.isEmpty());
    }
}