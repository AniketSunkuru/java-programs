public class OptimizedPower {
    // time O(log n) less than normal power calculation
    public static int findPower(int num ,int pow){
        if(pow == 0){
            return 1;
        }
        //if even power 2^6 = 2^3 * 2^3
        int halfPower = findPower(num, pow/2);
        int halfPowerSquare = halfPower*halfPower;
        //if odd power 2^5 = 2 * 2^2 * 2^2
        if(pow % 2 != 0){
            halfPowerSquare = num *halfPowerSquare;
        }
        return halfPowerSquare;
    }
    public static void main(String[] args) {
        System.out.println(findPower(2, 30));
    }
}

//if we write halfPowerSquare = findPower(num, x/2)*findPower(num, x/2)
//then the time complexcity is O(n) but in above its O(log n)