import java.util.*;

public class MapDemo {
    public static void main(String[] args) {
        Map<Integer, String> a = new HashMap<>();

        a.put(5, "Five");
        a.put(5, "TEN");
        a.put(10, "Five");
        a.put(3, "Three");
        a.put(3, "nine");
        a.put(20, "Eight");
        a.put(16, "Twenty");
        a.put(1, "One");

        System.out.println(a);
        System.out.println(a.get(2));
        System.out.println(a.containsKey(11));
        System.out.println(a.keySet());
        System.out.println(a.values());

        a.remove(10);
    }
}