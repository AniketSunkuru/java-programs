public class Abstraction {
    public static void main(String[] args) {
        //first the constructor of base class will be called
        Horse h =new Horse();
        // h.walk();
        //Animal a =new Animal()   error as abstract class object cant be made
    }
}
abstract class Animal{
    Animal(){
        System.out.println("I am A living Being");
    }
    void eat(){
        System.out.println("Eats");
    }
    abstract void walk();
}
class Horse extends Animal{
    Horse(){
        System.out.println("I eat Grass");
    }
    void walk(){
        System.out.println("Walkes on 4 legs");
    }
}