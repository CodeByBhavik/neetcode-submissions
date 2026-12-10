class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int r = 0 ; r < 9 ; r++){
            Set<Character> seen = new HashSet<>();
            for(int c = 0 ; c < 9; c++){
                char ch = board[r][c];
                if(ch == '.') continue;
                if(!seen.add(ch)) return false;
            }
        }

         for(int r = 0 ; r < 9 ; r++){
            Set<Character> seen = new HashSet<>();
            for(int c = 0 ; c < 9; c++){
                char ch = board[c][r];
                if(ch == '.') continue;
                if(!seen.add(ch)) return false;
            }
        }

        for(int boxRow = 0; boxRow < 9 ; boxRow += 3){
            for(int boxCol = 0; boxCol < 9 ; boxCol += 3){
                Set<Character> seen = new HashSet<>();
                for(int r = boxRow ; r < boxRow + 3 ; r++){
                    for(int c = boxCol; c < boxCol + 3 ; c++){
                        char ch = board[r][c];
                        if(ch == '.') continue;
                        if(!seen.add(ch)) return false;
                    }
                }
            }
        }
        return true;
    }
}
