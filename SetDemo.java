import java.util.*;

public class SetDemo {
    public static void main(String[] args) {

        TreeSet<String> set = new TreeSet<>(Collections.reverseOrder());

        set.add("Apple");
        set.add("Banana");
        set.add("Mango");
        set.add("Apple");

        System.out.println(set);
        System.out.println(set.size());
        System.out.println(set.isEmpty());
        System.out.println(set.hashCode());
    }
}

