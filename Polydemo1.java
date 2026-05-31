class Calculator {

    public void add(int a, int b) {
        System.out.println(a + b);
    }
    public void add(String a, String b) {
        System.out.println(a + b);
    }
    public void add(int a, int b, int c, int d) {
        System.out.println(a + b + c + d);
    }
}
public class Polydemo1 {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.add(20, 20);
        c.add(10, 10);
        c.add(10, 10, 10, 10);
    }
}