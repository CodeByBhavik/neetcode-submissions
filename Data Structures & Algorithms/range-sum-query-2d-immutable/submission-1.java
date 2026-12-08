class NumMatrix {
    int[][] S;
    public NumMatrix(int[][] matrix) {
        int row = matrix.length; int col = matrix[0].length;
        S = new int[row][col];
        for(int r = 0; r < row; r++){
            for(int c = 0 ; c < col ; c++){
                int left = 0;
                int corner= 0;
                int above = 0;
                if(r > 0) above = S[r-1][c];
                if(c > 0) left = S[r][c-1];
                if(r > 0 && c > 0) corner = S[r-1][c-1];

                S[r][c] = matrix[r][c] + left + above - corner;
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        int big = S[row2][col2];
        int top = 0;
        int left = 0;
        int corner = 0;

        if(row1 > 0) top = S[row1 -1][col2];
        if(col1 > 0) left = S[row2][col1 -1];
        if(row1 > 0 && col1 > 0) corner = S[row1 -1][col1-1];

        return big - top - left + corner ;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */