import java.util.*;

public class GCD {

    //we are using euclidean algorithum
    public static int gcd(int n1 ,int n2){
        int gcd = 1;
        while(n2 != 0){
            int temp = n2;
            n2 = n1%n2;
            n1 = temp;
        }
        return n1;

    }
    public static void main(String[] args) {
        int n1 = 20;
        int n2 = 40;
        System.out.println(gcd(n1, n2));
    }
}
