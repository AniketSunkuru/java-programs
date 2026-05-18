import java.util.*;

public class binaryToDecimal {
    public static int BtoD(int n){
        int pow=0;
        int dec=0;
       while (n>0) {
        int ld=n%10;
        dec=dec+ (int)(ld*Math.pow(2, pow));
        pow++;
        n= n/10;
       }
       return dec;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The Number :");
        int n= sc.nextInt();
       System.out.println( "The decimal of "+ n +" is"+BtoD(n));
      
    }
}
