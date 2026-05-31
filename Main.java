class Student {
    String name;
    int age;
    int enroll;
    String gender;
    static String School;
}

public class Main {
    public static void main(String[] args) {
        Student S1 = new Student();

        S1.name = "Ansh";
        S1.age = 20;
        S1.enroll = 69;
        S1.gender = "Don't know";
        Student.School = "Parul";

        System.out.println("Name: " + S1.name);
        System.out.println("Age: " + S1.age);
        System.out.println("Enroll: " + S1.enroll);
        System.out.println("Gender: " + S1.gender);
        System.out.println("School: " + Student.School);
    }
}