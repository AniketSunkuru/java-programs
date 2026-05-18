//time complexcity is O(2**(n+m)) as there are n+m cells

public class GridWays {
    // public static int GridWays(int i,int j,int n,int m){
    //     if(i==n-1 && j==m-1){// if it reaches(n-1,m-1)no of ways is 1
    //         return 1;
    //     }else if(i==n-1 || j==m-1){
    //         return 1;
    //     }
    //     int w1 = GridWays(i, j+1, n, m);//if we move right
    //     int w2 = GridWays(i+1, j, n, m);//if we move down
    //     return w1+w2;
    // }

    //factorial using math permutation formula O(n+m);
    public static int GridWaysLinear(int n,int m){
        return factorial(n-1+m-1)/(factorial(n-1) * factorial(m-1));
    }

    public static int factorial(int num){
        if(num==1){
            return 1;
        }
        num = num*factorial(num-1);
        return num;
    }
    public static void main(String[] args) {
        int n=3,m=3;
        // System.out.println(GridWays(0, 0, n, m));
        System.out.println(GridWaysLinear(n, m));
    }
}
