
import java.util.Scanner;

public class ExceptionH {
    public static void main(String[] args) {
        System.out.println("Progrsm Started");
        Scanner sc = new Scanner(System.in);
        try {
            int x = Integer.parseInt(sc.next());
            System.out.println(11 / x);
        } catch (NumberFormatException n) {
            System.out.println(" Please only Pass the Number");
        } catch (Exception e) {
            System.out.println("Cannot Divided by Zero");
        }
        System.out.println("Program Stopprd");
    }
}