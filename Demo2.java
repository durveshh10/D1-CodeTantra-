class Animal { 
    String name;


    public Animal(String aname){
        this.name = aname;
    }

    public void makenoise() {
        System.out.println("Animal make noise");
        }
    }

    class Cat extends Animal {

        String cname;
    
    public Cat(String cname, String aname) {
        super(aname);
        this.cname= cname;
    }

    public void makeNoise() {
        super.makenoise();
        System.out.println("Meow Meow");

    }
}
public class Demo2 {
    public static void main(String[] args) {
        Cat c = new Cat("Pearl", "mufa");
        
        System.out.println(c.cname + "\t" + c.name);
    }
}