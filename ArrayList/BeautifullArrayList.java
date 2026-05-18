import java.util.*;

public class BeautifullArrayList{
    public static ArrayList<Integer> beautifullArrayList(int n){
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(1);

        while(ans.size() < n){
            ArrayList<Integer> temp = new ArrayList<>();
            //generate odd no
            for(int el:ans){
                if((2*el) - 1 <= n){
                    temp.add((2*el) - 1 );
                }
            }
            //generate even no
            for(int el:ans){
                if((2*el) <= n){
                    temp.add((2*el));
                }
            }
            //you can add even no then odd no in the ans ArrayList the order doesn't matter
            ans = temp;
        }
        return ans;
    }
    public static void main(String args[]){
        ArrayList<Integer> result = beautifullArrayList(5);
        for(int i=0;i<result.size();i++){
            System.out.println(result.get(i));
        }
    }
}