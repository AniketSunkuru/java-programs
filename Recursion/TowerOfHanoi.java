public class TowerOfHanoi {
    //n is the no of discs
    public static void towerOfHanoi(int n,String src,String helper,String des){
        if(n==1){
            System.out.println("transfer disc " +n +" from " +src +" to "+des);
            return;
        }
        //step 1 shift n-1 discs to helper tower so helper tower become destination and destination tower become helper
        towerOfHanoi(n-1,src,des,helper);
        //step 2 shift the largest disc from src to des
        System.out.println("transfer disc " +n+" from "+src +" to "+des);
        //step 3 transfer the n-1 disc from helper to destination using src as a helper
        towerOfHanoi(n-1, helper, src, des);
    }
    public static void main(String args[]){
        towerOfHanoi(3, "S", "H", "D");
    }
}
