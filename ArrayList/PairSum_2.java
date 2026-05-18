import java.util.*; 

//Find if any pair in a sorted and rotated ArrayList has targeted sum

//2 pointer approach TC=O(n)
public class PairSum_2{
    public static Boolean pairSum(ArrayList<Integer> list,int target){
        int pivot = 0;
        for(int i = 0; i < list.size()-1; i++){
            if(list.get(i) > list.get(i+1)){
                pivot = i;
                break;
            }
        }
        //11,15,6,8,9,10 pivot = 1 (right = 15)
        int right = pivot;//largest no
        int left = pivot+1;//smallest no
        int n = list.size();
        while(left != right){
            if(list.get(left) + list.get(right) == target){
                return true;
            }else if(list.get(left) + list.get(right) < target){
                left = (left+1)%n;
            }else{
                right = (n+right-1)%n;
            }
        }
        return false;
    }
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
        System.out.println( pairSum(list,14));
    }
}