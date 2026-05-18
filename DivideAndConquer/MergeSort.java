//Time complexcity = O(nlogn)
//space COmplexcity = O(n)
//this approch is called dept first
public class MergeSort {
    public static void printArray(int arr[]){
       for(int i=0;i<arr.length;i++){
        System.out.print(arr[i] +" ");
       }
    }
    public static void mergesort(int arr[],int si,int ei){
        if(si >= ei){
            return;
        }
        int mid = si+(ei-si)/2; //(si+ei)/2
        //sort left part
        mergesort(arr, si, mid);
        //sort Right part
        mergesort(arr, mid+1, ei);
        //merge both parts
        merge(arr,mid,si,ei);
    }

    public static void merge(int arr[],int mid,int si,int ei){
        //left(0-3) and right (4-6) length = 6-0+1  = 7
        int temp[] = new int[ei-si+1];
        //left array pointer
        int i =si;
        //Right array pointer
        int j=mid+1;
        //temp array pointer
        int k = 0;

        while(i<=mid && j <=ei){
            if(arr[i] > arr[j]){
                temp[k] = arr[j];
                j++;
            }
            else{
                temp[k] = arr[i];
                i++;
            }
            k++;
        }

        //if some elements are left in left sub array(if the no's are equal in both arr are left)
        while(i <= mid){
            temp[k++] = arr[i++];
        }
        //if some elements are left in right sub array
        while( j <=ei){
            temp[k++] = arr[j++];
        }

        
        for(k = 0,i =si;k<temp.length;k++,i++){
            arr[i] = temp[k];
        }
    }
    public static void main(String args[]){
        int arr[] = {6,3,9,5,2,8};
        mergesort(arr, 0, arr.length-1);
        printArray(arr);
    }
}
