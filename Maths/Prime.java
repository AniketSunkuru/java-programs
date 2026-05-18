import java.util.*;

public class Prime {
    public static boolean isPrime(int n){
        if(n==2){
            return true;
        }
        //as n=root n * root n
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The No :");
        int n= sc.nextInt();
        System.out.println(isPrime(n));
    }
      
}
