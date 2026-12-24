class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character>set=new HashSet<>();
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                 if(board[i][j] == '.')
                 {
                    continue;
                 }
                 else if(set.contains(board[i][j]))
                 {
                    return false;
                 }
                 set.add(board[i][j]);
            }
            set.clear();
        }
        HashSet<Character>set1=new HashSet<>();
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                 if(board[j][i] == '.')
                 {
                    continue;
                 }
                 else if(set1.contains(board[j][i]))
                 {
                    return false;
                 }
                 set1.add(board[j][i]);
            }
            set1.clear();
        }
        HashSet<Character>set2=new HashSet<>();
        for(int i=0;i<9;i++)
        {
            set2.clear();
            int row=(i/3)*3;
            int col=(i%3)*3;
            for(int k=row;k<row+3;k++)
            {
                for(int h=col;h<col+3;h++)
                {
                 if(board[k][h] == '.')
                 {
                    continue;
                 }
                 else if(set2.contains(board[k][h]))
                 {
                    return false;
                 }
                 set2.add(board[k][h]);
                }
            }
        }
        return true;
    }
}