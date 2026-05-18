import java.util.*;
public class isDuplicateParenthesis{
    public static Boolean isDuplicate(String str){
        Stack<Character> S = new Stack<>();

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if( ch == ')'){
                int count =0;
                while(S.peek() !=  '('){
                    S.pop();
                    count++;
                }
                if(count < 1){
                    return true;//returns there is  duplicate
                }else{
                    S.pop();
                }
            }else{
                S.push(ch);
            }
        }
        return false;
    }
    public static void main(String args[]){
        String str = "(((a+b)+(b+d)))";
        System.out.println(isDuplicate(str));
    }
}