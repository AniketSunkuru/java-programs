import java.util.*;

class FindLengthStr {
 public static int findLength(String str,int i){
  if( i == str.length()){
    return 0;
  }
  return 1+findLength(str, i+1);
  
 }

  public static void main(String[] args) {
   System.out.println(findLength("Aniket", 0));
  }
}