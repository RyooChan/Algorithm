class NumMatrix {
    int[][] prefix;

    public NumMatrix(int[][] matrix) {
        // 굳이 +1 을 해주는 이유는 위의 값을 구할 때 -1 을 해줘야되는데 그게 귀찮아서.
        prefix = new int[matrix.length + 1][matrix[0].length + 1];

        // 0,0 부터 시작하는 모든 사각형을 다 구해야 한다.
        // 이것도 누적합
        // 지금 matrix + 위의 사각형 + 왼쪽 사각형 - 위/왼쪽 사각형 겹치는 부분 = 지금까지의 사각형


        for(int i=0; i<matrix.length; i++) {
            for(int j=0; j<matrix[0].length; j++) {
                // 현재 matrix + 위쪽 + 왼쪽 - 겹치는거
                prefix[i+1][j+1] = matrix[i][j] + prefix[i+1][j] + prefix[i][j+1] - prefix[i][j];
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        // 0,0부터 최종 범위까지 구해서 - 위쪽 사각형 빼고 - 왼쪽 사각형 빼고 + 둘다 빠진부분 더하면 됨
        return prefix[row2+1][col2+1] - prefix[row1][col2+1] - prefix[row2+1][col1] + prefix[row1][col1];
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */
