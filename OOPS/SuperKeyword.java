public class SuperKeyword {
    public static void main(String[] args) {
        Tiger t = new Tiger();
        // System.out.println(t.Name);
    }
}

class Animal{
    String Name;
    Animal(){
        System.out.println("These are Living Beings");
    }
}
class Tiger extends Animal{
    Tiger(){
        super.Name = "tiger";
        System.out.println("It is a carnivor");
    }
}
