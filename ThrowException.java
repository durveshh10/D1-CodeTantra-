import java.util.Scanner;

public class ThrowException {
    public static void gentrate() throws Exception {
        Scanner sc = new Scanner(System.in);
        int x = Integer.parseInt(sc.next());  
        System.out.println(11 / x);            
        Class.forName("java.lang.String");
    }
    public static void main(String[] args) {
        try {
            gentrate();
        } 
        catch (ClassNotFoundException e) {
            System.out.println("Class not found exception occurred");
        } 
        catch (Exception e) {
            System.out.println("Some exception occurred");
        }
    }
}
