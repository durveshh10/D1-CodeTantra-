class Device {
    void powerOn() {
        System.out.println("Device is powered on");
    }
}
class Computer extends Device {
    void process() {
        System.out.println("Computer processes data");
    }
}
class Laptop extends Computer {
    void carry() {
        System.out.println("Laptop is portable");
    }
}
public class Multi_Level_Inheritance {
        public static void main(String[] args) {
        Laptop l1 = new Laptop();

        l1.powerOn();
        l1.process();
        l1.carry();
    }
}