public class SumOfNaturalNo {
    public static int Sum(int n){
        if(n==1){
            return 1;
        }
        int sum  = n+ Sum(n-1);
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(Sum(4));
    }
}
