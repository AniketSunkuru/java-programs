// We are given a stringS,we need to find the count of all contiguous substrings starting and ending
//  with the same character.
public class contiguousString {
    public static int ContiguousString(String str,int i){
        if(i == str.length()){
            return 0;
        }
        int count = 0;
        for(int j=i;j<str.length();j++){
            if(str.charAt(i) == str.charAt(j)){
                count++;
                //to print the sub strings
                // for(int k=i;k<=j;k++){
                //     System.out.print(str.charAt(k));
                // }
                // System.out.println();
            }
        }
        return count+ContiguousString(str, i+1);
    }
    public static void main(String args[]){
        System.out.println(ContiguousString("abcab",0));
    }
}
 