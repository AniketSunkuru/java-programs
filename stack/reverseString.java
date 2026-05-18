import java.util.*;
public class reverseString{
    public static String reverse(Stack<Character> s,String str){
        int idx = 0;
        while(idx < str.length()){
            s.push(str.charAt(idx));
            idx++;
        }
        StringBuilder result = new StringBuilder();
        while(!s.isEmpty()){
            char top = s.pop();
            result.append(top);
        }

        return result.toString();
    }
    public static void main(String args[]){
        Stack<Character> s = new Stack();
        String result = reverse(s,"abc");
        System.out.println(result);
    }
}