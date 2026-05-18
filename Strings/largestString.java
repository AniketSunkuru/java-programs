import java.util.*;

public class largestString {
    public static void main(String[] args) {
        String fruits[] = {"apple" , "Mango" , "bannana"};
        String largest = fruits[0];
        for(int i=0;i<fruits.length;i++){
            if(largest.compareToIgnoreCase(fruits[i]) < 0){
                largest = fruits[i];
            }
        }

        System.out.println("THe Largest String  is :" + largest);
    }
}

//Time Complexcity  O(X * n)
// where X :is length of largest string and
//       n is no of strings