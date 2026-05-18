public class N_Queens {
    //we will check only these 3 as we place the quuens from the top
    public static boolean isSafe(char board[][],int row,int col){
        //vertical up(here col remain const)
        for(int i=row-1;i>=0;i--){
            if(board[i][col] == 'Q'){
                return false;
            }
        }
        //left Diagonal
        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        // Right Diagonal
        for(int i=row-1,j=col+1;i>=0 && j<board.length;i--,j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        return true;
    }

    public static void nQueens(char board[][],int row){
        if(row == board.length){
            printBoard(board); //prints all sol
            // count++;
            return;
        }
        //j is the col
       for(int j=0;j<board.length;j++){
        if(isSafe(board,row,j)){
            board[row][j] = 'Q';
            nQueens(board,row+1);
            board[row][j] = '.';//Backtracking
        }
       }
    }

// //if we want to print a single solution
//     public static boolean nQueens(char board[][],int row){
//         if(row == board.length){
//             return true;
//         }
//        for(int j=0;j<board.length;j++){
//         if(isSafe(board,row,j)){
//             board[row][j] = 'Q';//we have placed the 1 st queen
//             //this checks whether we can place n-1 queens
//             if(nQueens(board,row+1)){
//                 return true;
//             }
//             board[row][j] = '.';//Backtracking
//         }
//        }
//        return false;
//     }

    public static void printBoard(char board[][]){
        System.out.println("-----chess board -----");
        int n = board.length;
         for(int i=0;i<n;i++){
            for(int j =0 ;j<n;j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }

    static int count = 0;
    public static void main(String[] args) {
        int n=4;
        char board[][] = new char[n][n];
        //intialsie with '.'
        for(int i=0;i<n;i++){
            for(int j =0 ;j<n;j++){
                board[i][j] = '.';
            }
        }
        nQueens(board,0);
        System.out.println("Total possible solutions for n queens is :"+count);
    //if we want to print any one sol
        // if(nQueens(board,0)){
        //     System.out.println("Solution i posible");
        //     printBoard(board);
        // }else{
        //     System.out.println("Solution is not possible");
        // }
    }
}
