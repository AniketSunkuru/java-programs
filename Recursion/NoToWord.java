public class NoToWord {
    public static void convertNo(int n){
        String nos[]= {"zero","one","two","three","four","five","six","seven","eight","nine"};
        if( n ==0){
            return;
        }
        int lastDigit = n%10;
       //print digit from last to first
        System.out.print(nos[lastDigit]+" ");
         convertNo(n/10);

       //print digit from  first to last
        //   convertNo(n/10);
        // System.out.print(nos[lastDigit]+" ");
        
    }
    public static void main(String[] args) {
        convertNo(2019);
    }
}
