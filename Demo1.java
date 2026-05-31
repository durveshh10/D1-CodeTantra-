class Parent {
    String car = "Thar";

    public void work() {
        System.out.println("Working for 10 hours");
    }
}

class Child extends Parent {
    int studyTime;
    String car = "G-Wagon";

    public void work() {
        super.work();
        System.out.println("Papa ki car: " + super.car);
        System.out.println("--------------");
        System.out.println("Working for 10 / 2 hours");
    }
}

public class Demo1 {
    public static void main(String[] args) {
        Child c1 = new Child();
        // c1.studyTime = 5;
        // System.out.println(c1.studyTime);
        System.out.println(c1.car);
        c1.work(); //
    }
}
