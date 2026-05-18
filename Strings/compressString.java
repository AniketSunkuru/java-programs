// Write a Java program to perform basic string compression using counts of repeated characters.

public class compressString {
    public static String compress(String str){

        // String newStr = "";
        StringBuilder sb = new StringBuilder("");
        
        for(int i=0;i<str.length();i++){
            Integer count = 1;
            while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)){
                count++;
                i++;
            }
            // newStr += str.charAt(i);
            sb.append(str.charAt(i));
            if(count > 1){
                // newStr += count.toString();
                sb.append(count.toString());
            }
        }
        // return newStr;
        return sb.toString();

    }
    public static void main(String[] args) {
        String str = "aaabbccdd";
        System.out.println(compress(str));
    }
}

//O(n) as there are 2 loops but there is only one variable 'i'
