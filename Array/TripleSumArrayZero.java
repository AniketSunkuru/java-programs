// Write a Java program to find all unique triplets in an array that sum to zero.
import java.util.*;

public class TripleSumArrayZero {
    public static void TripleSum(int arr[]){
        
        Set<List<Integer>> result = new HashSet<>(); // no duplicate triplets
        int n = arr.length;

        for(int i=0;i<n-2;i++){
            for(int j=i+1;j<n-1;j++){
               for(int k=j+1;k<n;k++){
                    if(arr[i]+arr[j]+arr[k]==0){
                        //creates a list of 3 elemnets
                        List<Integer> triplet = Arrays.asList(arr[i],arr[j],arr[k]);
                        Collections.sort(triplet);//make sure [1,-1,0]and[-1,0,1] are same
                        result.add(triplet);//only unique triplets
                    }
               }
            }
        }
        //print result
        for(List<Integer> triplet:result){
            System.out.println(triplet);
        }
    }
    public static void main(String[] args) {
        int arr[] ={-1,0,1,2,-1,-4};
        TripleSum(arr);
    }
}