public class Interface {
    public static void main(String args[]){
        King k = new King();
        k.moves();
    }
}
interface ChessPlayer{
    void moves();
}
interface Topper{
    void marks();
}

class King implements ChessPlayer,Topper{
    public void moves(){
        System.out.println("up,down,left,right,Diagonal( By 1 step)");
    }
    public void marks(){
        System.out.println("Finall marks");
    }
}

class Rook implements ChessPlayer{
    public void moves(){
        System.out.println("up,down,left,right");
    }
}