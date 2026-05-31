abstract class GParent {
    public abstract void getCar();
    public abstract void getLand();
}
abstract class Parent extends GParent {
    @Override
    public void getCar() {
        System.out.println("BMW M8");
    }
}
class Child extends Parent {
    @Override
    public void getLand() {
        System.out.println("got the farm land");
    }
}
public class AbsDemo1 {
    public static void main(String[] args) {
        GParent p = new Child();
        p.getCar();
        p.getLand();
    }
}