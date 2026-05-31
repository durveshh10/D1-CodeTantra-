class Person {
    void speak() {
        System.out.println("Person can speak");
    }
}
class Teacher extends Person {
    void teach() {
        System.out.println("Teacher teaches students");
    }
}
class Doctor extends Person {
    void treat() {
        System.out.println("Doctor treats patients");
    }
}
public class Hierarchical {
    public static void main(String[] args) {
        Teacher t = new Teacher();
        t.speak();
        t.teach();
        Doctor d = new Doctor();
        d.speak();
        d.treat();
    }
}