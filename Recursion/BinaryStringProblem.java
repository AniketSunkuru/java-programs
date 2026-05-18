// You are given an integer n. Your task is to generate all binary strings of length n
// such that no two 1's appear consecutively.
public class BinaryStringProblem {
    public static void binaryString(String str,int n,int lastPlace){
        if(n == 0){
            System.out.println(str);
            return;
        }
        // //kaam
        // if(lastPlace == 0){
        //     //call for n-1 th place
        //     binaryString(str+"0", n-1, 0);
        //     binaryString(str+"1", n-1, 1);
        // }
        // else{
        //     binaryString(str+"0", n-1, 0);
        // }


        //insted of calling binaryString 2 times when lastPlace is 0
        binaryString(str+"0", n-1, 0);
        if(lastPlace == 0){
            binaryString(str+"1", n-1, 1);
        }
    }
    public static void main(String[] args) {
      binaryString("", 3, 0);
    }
}
