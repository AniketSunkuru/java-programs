public class Polymorphism {
    public static void main(String args[]){
        Calculator c =new Calculator();
    //     System.out.println(c.sum(3,8));
    //    System.out.println( c.sum((float)9.23,(float)7.3));;
    //     System.out.println(c.sum(3,2,1));

        Deer d =new Deer();
        d.eat();
    }
}

//function overLoading(compile time polymorphism)
class Calculator{
    int sum(int a,int b){
        return a+b;
    }
    float sum(float a,float b){
        return a+b;
    }
    int sum(int a,int b,int c){
        return a+b+c;
    }
}

//function overriding(Run time polymorphism)
class Animal{
    void eat(){
        System.out.println("eats Anything");
    }
}
class Deer extends Animal{
    void eat(){
        System.out.println("eats Grass");
    }
}