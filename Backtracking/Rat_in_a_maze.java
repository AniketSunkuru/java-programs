public class Rat_in_a_maze {
    public static int noOfWays(int maze[][],int i,int j,int n,int m,boolean visited[][]){
        //check whether the path is safe or not
        if(i <0 || j<0 || i>=n || j>=m ||visited[i][j] ||maze[i][j] == 0){
            return 0;//abort path
        } 
        //base case
        if(i == n-1 && j== m-1){
            printMaze(visited);
            return 1;
        }
        //without visited array the rat will be in a infinite loop
        visited[i][j] = true;
        
        //as the rat can move in all four directions
        int right = noOfWays(maze, i, j+1, n, m, visited);
        int left = noOfWays(maze, i, j-1, n, m, visited);
        int down = noOfWays(maze, i+1, j, n, m, visited);
        int up = noOfWays(maze, i-1, j, n, m, visited);
        
        //backtracking(it happens when we reach the base case or if the path is not safe)
        visited[i][j] = false;//if we donot mark visited false other paths canot be formed(as they may use some part of this path )

        // S → A → B      Path 1: S → A → B
        //      ↓         Path 2: S → A → C → D
        //      C → D    If you don’t unmark A: path 2 is blocked at A


        //total no ways by which the rat can reach the destination
        return right+left+down+up;
    }

    public static void printMaze(boolean visited[][]){
        for(int i=0;i<visited.length;i++){
            for(int j=0;j<visited[0].length;j++){
               if(visited[i][j] == true){
                System.out.print(1+" ");
               }else{
                System.out.print(0+" ");
               }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int maze[][] = { { 1, 0, 0, 0 },
                        { 1, 1, 0, 1 },
                        { 0, 1, 0, 0 },
                        { 1, 1, 1, 1 } };
        int n=4,m=4;
        boolean visited[][] = new boolean[n][m];
        System.out.println( "The no of ways are:"+noOfWays(maze,0,0,n,m,visited));

    }
}
