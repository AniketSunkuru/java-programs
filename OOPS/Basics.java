public class Basics {
    public static void main(String args[]){
        Pen p1 = new Pen();
        p1.setColor("green");
        System.out.println(p1.getColor());

        BankAccount b = new BankAccount();
        b.userName = "Aniket";
        //password can't be changed directly as it's private
        // b.passWord = "Sunkuru";
        b.setPass("Sunkuru");

        Student s1 = new Student();
        s1.name = "ANkita";
        s1.marks = 98;
        Student s2 = new Student(s1);

        Cat c = new Cat();
        c.name = "cat";
    }
}

class Pen{
   private String color;
   private int tip;

   //getters
   String getColor(){
        return this.color;
   }
    //Setter
    void setColor( String newColor){
        color = newColor;
    }

    void setTip( int tip){
        this.tip = tip;
    }
}
class BankAccount{
    protected String userName;
    private String passWord;

    public void setPass(String newPassword){
        passWord = newPassword;
    }
}
class Student{
    int marks;
    String name;

    //non Parameterise constructor
    Student(){
        System.out.println("COnstructor called");
    }
    //Parameterosed constructor
    Student(String name){
        this.name = name;
    }
    //copy constructor
    Student( Student s1){
        this.marks = s1.marks;
        this.name = s1.name;
    }
}

class Animal{
    String color;
    String name;
    int age;

    void eat(){
        System.out.println("eats");
    }
}

class Cat extends Animal{
    void run(){
        System.out.println("runs");
    }
}