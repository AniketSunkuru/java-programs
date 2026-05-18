public class PowerOfNo {
// Time = O(n) Space O(n)
    public static int findPower(int num ,int x){
        if(x==0){
            return 1;
        }
       int PowerOfN = num *findPower(num, x-1);
       return PowerOfN;
    }
    public static void main(String[] args) {
        System.out.println(findPower(2, 30));
    }
}
