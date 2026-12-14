class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<9;i+=3) {
            for(int j=0;j<9;j+=3) {
                HashSet<Character> set=new HashSet<>();
                for(int row=i;row<i+3;row++) {
                    for(int col=j;col<j+3;col++){
                        char c=board[row][col];
                        if(c=='.') continue;
                        if(set.contains(c)) return false;
                        else set.add(c);
                    }
                }
            }
        }
        
        for(int i=0;i<9;i++){
        HashSet<Character> rm=new HashSet<>();
        HashSet<Character> cm=new HashSet<>();
            for(int j=0;j<9;j++){
                char c=board[i][j];
                char r=board[j][i];
                 if(c!='.'){
                    if(cm.contains(c)) return false;
                    else cm.add(c);
                 }
                 if(r!='.'){
                    if(rm.contains(r)) return false;
                    else rm.add(r);
                 }
            }
        }
        return true;
    }
}
