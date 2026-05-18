public class KeypadCombinations {
     static String[] keypad = {
            "",     // 0
            "",     // 1
            "abc",  // 2
            "def",  // 3
            "ghi",  // 4
            "jkl",  // 5
            "mno",  // 6
            "pqrs", // 7
            "tuv",  // 8
            "wxyz"  // 9
    };

    public static void combinations(String digits,int index,StringBuilder current){
        //base case
        if(index == digits.length()){
            System.out.println(current.toString());
            return;
        }
        int digit = digits.charAt(index)-'0';
        String letters = keypad[digit];

        for(int i=0;i<letters.length();i++){
            current.append(letters.charAt(i));
            combinations(digits, index+1, current);
            current.deleteCharAt(current.length()-1);
        }
    }
    public static void main(String[] args) {
        String digits = "23";
        combinations(digits, 0, new StringBuilder());
    }
} 
