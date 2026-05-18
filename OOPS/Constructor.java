public class Constructor {
    public static void main(String[] args) {
        Lambo l = new Lambo();
        //here the constructor of base class will be called first  
    }
}
class Car{
    Car(){
        System.out.println("THis is A Car");
    }
}
class Lambo extends Car{
    Lambo(){
        System.out.println("This ia A Racing car");
    }
}

// An instance block is a block of code enclosed in {} 
//outside of any method or constructor,
// and it runs every time an object is created, just before the constructor.

//class Example {
//     {
//         // This is an instance block
//         System.out.println("Instance block executed");
//     }

//     public Example() {
//         System.out.println("Constructor executed");
//     }
// }