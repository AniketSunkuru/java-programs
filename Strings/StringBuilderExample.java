public class StringBuilderExample {
    public static void main(String[] args) {

        // Using StringBuilder (efficient - O(n))
        StringBuilder sb = new StringBuilder();
        for (char ch = 'a'; ch <= 'z'; ch++) {
            sb.append(ch);
        }
        System.out.println("Using StringBuilder: " + sb);

       
    }
}
