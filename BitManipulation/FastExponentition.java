public class FastExponentition {
    public static int fastExpo(int a,int n){
        int ans = 1;
        while(n>0){
            if((n&1) != 0){
                ans = ans *a;
            }
            a = a*a;
            n =n>>1;
        }
        return ans;
    }

    //MODULAR EXPONENTIATION

    // Calculates (a^b) % m
    // public static long modExp(long a, long b, long m) {
    //     long result = 1;
    //     a = a % m;
    //     while (b > 0) {
    //         if ((b & 1) == 1) result = (result * a) % m;
    //         a = (a * a) % m;
    //         b >>= 1;
    //     }
    //     return result;
    // }

    public static void main(String args[]){
        System.out.println(fastExpo(5, 3));
    }
}


