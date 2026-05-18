import java.util.*;

public class palindromeString {
    public static boolean isPalindrome(String word){
        // Remove non-alphanumeric characters and convert to lowercase
        word = word.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int n = word.length();
        for(int i=0;i<n/2;i++){
            if(word.charAt(i) != word.charAt(n-i-1)){
                //not a palindrome
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String word = "noon";
        System.out.println(isPalindrome(word));
    }
}
