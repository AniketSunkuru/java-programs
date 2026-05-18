class TilingProblem{
    public static int tilingProblem(int n){
        if(n==0 || n==1){
            return 1;
        }
        //for verticall choise
        int fnm1 = tilingProblem(n-1);
        // for horizantal choise
        int fnm2 = tilingProblem(n-2);
        int totalWays = fnm1+fnm2;
        return totalWays;
    }
    public static void main(String args[]) {
        System.out.println(tilingProblem(4));
    }
}             