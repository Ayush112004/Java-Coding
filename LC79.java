public class LC79 {
    int[][]direction={[1,0],[0,1],[-1,0],[0,-1]};
    static boolean helper(char[][]board,String word,int row,int col,int i,int r,int c,int index){
        row=board.length;
        col=board[0].length;
        if(i==board.length){
            return true;
        }
        if(row>=r || col>=c || row<0 || col<0 || board[row][col]!=word.charAt(index) || word[row][col]!="!"){
            return false;
        }
    }
    public static void main(String[] args) {
        
    }
}
