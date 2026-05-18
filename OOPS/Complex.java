//Print the sum,difference and product of two complexnumbers
// by creating a class named 'Complex' with separate methods for each
// operation whose real and imaginary parts are entered by the user
public class Complex{
    public static void main(String[] args) {
        ComplexNo a =new ComplexNo(4,8);
        ComplexNo b =new ComplexNo(3,6);
        //c,d,e are variables whose return type is ComplexNo
        ComplexNo c = ComplexNo.add(a, b);
        ComplexNo d = ComplexNo.sub(a, b);
        ComplexNo e = ComplexNo.multiply(a, b);
        
        c.printComplex();
        d.printComplex();
        e.printComplex();
    }
}

class ComplexNo{
   int real;
   int imag;

   public ComplexNo(int r, int i){
        real = r;
        imag = i;
   }
   //return type is ComplexNo for the function
   public static ComplexNo add(ComplexNo a,ComplexNo b){
        return new ComplexNo((a.real+b.real), (a.imag+b.imag));
   }
    public static ComplexNo sub(ComplexNo a,ComplexNo b){
        return new ComplexNo((a.real-b.real), (a.imag-b.imag));
   }
    public static ComplexNo multiply(ComplexNo a,ComplexNo b){
        return new ComplexNo(((a.real*b.real)-(a.imag*b.imag)),((a.real*b.imag)+(a.imag*b.real)));
   }
   public void printComplex(){
    if(real ==0 && imag != 0 ){
        System.out.println(imag+"i");
    }
    else if(imag == 0 && real != 0 ){
        System.out.println(real);
    }
    else{
        System.out.println(real+"+"+imag+"i");
    }
   }
}