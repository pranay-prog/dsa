import java.util.HashMap;

public class hashmapdemo {
    public static void main(String[] args) {

        // Create a HashMap
        HashMap<Integer, String> map = new HashMap<>();

        // put() - Add key-value pairs
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Orange");

        System.out.println("Initial Map: " + map);

        // get() - Get value using key
        System.out.println("Value of key 2: " + map.get(2));

        // containsKey()
        System.out.println("Contains key 3? " + map.containsKey(3));

        // containsValue()
        System.out.println("Contains value 'Apple'? " + map.containsValue("Apple"));

        // put() - Update existing key
        map.put(2, "Mango");
        System.out.println("After updating key 2: " + map);

        // remove()
        map.remove(3);
        System.out.println("After removing key 3: " + map);

        // size()
        System.out.println("Size: " + map.size());

        // keySet()
        System.out.println("Keys: " + map.keySet());

        // values()
        System.out.println("Values: " + map.values());

        // entrySet()
        System.out.println("Entries: " + map.entrySet());

        // Traverse using entrySet()
        System.out.println("\nTraversing HashMap:");
        for (HashMap.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(
                "Key = " + entry.getKey() +
                ", Value = " + entry.getValue()
            );
        }

        // isEmpty()
        System.out.println("\nIs Empty? " + map.isEmpty());

        // clear()
        map.clear();
        System.out.println("After clear(): " + map);

        // isEmpty() after clearing
        System.out.println("Is Empty Now? " + map.isEmpty());
    }
}