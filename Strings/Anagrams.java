import java.util.*;

public class Anagrams {
    public static boolean checkAnagram(String str1 ,String str2){
       
        //covert to lower case so that we donot need to check separately for lower and upper case
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        if(str1.length() != str2.length()){
            return false;
        }
        char str1CharArray[] = str1.toCharArray();
        char str2CharArray[] = str2.toCharArray();

        Arrays.sort(str1CharArray);
        Arrays.sort(str2CharArray);

        return Arrays.equals(str1CharArray, str2CharArray);
    }
    public static void main(String[] args) {
        String str1 ="race";
        String str2 ="care";
        boolean result =checkAnagram(str1, str2);
        if(result){
            System.out.println("The two strings are anagram");
        }
        else{
            System.out.println("Not anagram");
        }
    }
}
