class ReverseWords {
  public static void reverseWords(String s) {
    //trim: removes spaces from front and back
    //split("\\s+"): sperates words when there is space or tab and stores in a array
    String words[] = s.trim().split("\\s+");

    for(int i= words.length-1;i>=0;i--){
        System.out.print(words[i]);
        if(i != 0) System.out.print(" ");
    }
  }
  public static void main(String args[]){
    String s = "the sky is blue";
    reverseWords(s);
  }
}