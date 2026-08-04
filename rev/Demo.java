import java.util.HashMap;
import java.util.ArrayList;

public class Demo {
    public static void main(String[] args) {

        HashMap<String, ArrayList<Integer>> map = new HashMap<>();

        map.put("Math", new ArrayList<>());
        map.get("Math").add(95);
        map.get("Math").add(88);

        String str = "Math";

        if (map.containsKey(str)) {
            map.get(str).add(100);
        }

        System.out.println(map);
    }
}