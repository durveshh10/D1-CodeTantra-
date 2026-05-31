import java.util.*;

public class Q {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for (int i = 0; i < 8; i++) {
            set.add(sc.nextInt());
        }

        System.out.println(set);
    }
}