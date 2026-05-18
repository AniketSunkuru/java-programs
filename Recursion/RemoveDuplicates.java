public class RemoveDuplicates {
    public static void  removeduplicates(String str,boolean map[],int i,StringBuilder newStr){
        if(i == str.length()){
            System.out.println(newStr);
            return;
        }
        char currChar = str.charAt(i);
        //a-a =0, b-a =1
        if(map[currChar - 'a'] == true){
            removeduplicates(str, map, i+1, newStr);
        }
        else{
            map[currChar -'a'] = true;
            removeduplicates(str, map, i+1, newStr.append(currChar));
        }
    }
    public static void main(String[] args) {
        removeduplicates("appnacollege", new boolean[26], 0, new StringBuilder(""));
    }
}
