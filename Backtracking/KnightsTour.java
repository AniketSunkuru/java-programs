//hard Question
public class KnightsTour {
    static int N = 8;
    //horse(knight) can move in 8 possible ways i.e(+2,-1),....
    static int[] rowMove = {2,2,1,1,-1,-1,-2,-2};
    static int[] colMove = {-1,1,-2,2,-2,-1,1,2};

    public static boolean isSafe(int board[][],int row,int col){
        if(row<0 || col <0 ||row>=N || col>=N ||board[row][col] != -1){
            return false;
        }
        return true;
    }

    public static boolean knightsMove(int [][]board,int moveNo,int row,int col){
        //Base case
        if(moveNo == (N*N)){
            printBoard(board);
            return true;
        }

        for(int k=0;k<8;k++){
            int nextRow = row +rowMove[k];
            int nextCol = col +colMove[k];

            if(isSafe(board,nextRow,nextCol)){
                board[nextRow][nextCol] = moveNo;

                //checks whether solution exsits in next to next row as nextrow become row when we call
                if(knightsMove(board,moveNo+1,nextRow,nextCol)){
                    return true;
                }
                //if solution doesnot exist backtrack
                board[nextRow][nextCol] = -1;
                
            }
        }
        //if solution doesnot exsist even after backtracking
        return false;
    }

    public static void printBoard(int board[][]){
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
                System.out.print(board[i][j] +" ");
            }
            System.out.println();
        }
    }
     public static void main(String[] args) {
       
        int board[][] = new int[8][8];
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                board[i][j] = -1;
            }
        }
        board[0][0] = 0;

        if(knightsMove(board,1,0,0)){
            System.out.println("Solution exists");
        }
        else{
            System.out.println("Solution not exsits");
        }
    }
}
