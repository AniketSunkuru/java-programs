//no of SubString is 2**n where n is the len of str
//time complexcity =O(n*(2**n)) as n time is required to find one subString
public class SubSet{
    public static void findSubSet(String str,int i,String ans){
        if(i == str.length()){
            if(ans.length() == 0){
                System.out.println("null");
            }else{
                System.out.println(ans);
            }
            return;
        }
        //if the char does not want to add in subString
        findSubSet(str,i+1,ans);
        //if yes
        findSubSet(str,i+1,ans+str.charAt(i));
    }
    public static void main(String[] args) {
        String str = "abc";
        String ans = "";
        findSubSet(str, 0, ans);
    }
}
