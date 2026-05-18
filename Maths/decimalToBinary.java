import java.util.*;

public class decimalToBinary{
    public static int DtoB(int n){
    int bin =0;
    int pow=0;
    while(n>0){
        int rem =n%2;
        bin = bin+(int)(rem*Math.pow(10, pow));
        pow++;
        n =n/2;
    }
        return bin;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a no");
        int n= sc.nextInt();
        System.out.println(DtoB(n));
    }
}
