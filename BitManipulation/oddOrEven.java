public class oddOrEven {
    public static void oddEven(int n){
        int bitMask =1;
        if((n & bitMask) == 0){
            System.out.println("Even no");
        }
        else{
            System.out.println("Odd no");
        }
    }

    public static void main(String[] args) {
       oddEven(11);
    }

}

