//time complexcity is O(n*n!) as no of permutation is n! and there are n places

public class Permutation {
    public static void findPermutations(String str,String ans){
        if(str.length() == 0){
            System.out.println(ans);
            return;
        }
        for(int i=0;i<str.length();i++){
            char curr = str.charAt(i);
            //this line removes char at i as in substring as last char is not included in subst5ing function
            String newStr = str.substring(0,i)+str.substring(i+1);//if we not write the ending index it is till len of str 
            findPermutations(newStr, ans+curr);
        }
    }
    public static void main(String[] args) {
        String str = "abc";
        String ans ="";
        findPermutations(str,ans);
    }
}
