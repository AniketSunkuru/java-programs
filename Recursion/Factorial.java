public class Factorial {
    public static int fact(int num){
        if(num == 0 ){
            return 1;
        }
        int FNM1 = fact(num-1);
        int FN = num * FNM1;
        return FN;
    }
    public static void main(String[] args) {
        System.out.println(fact(4));
    }
    
}
