public class Arrays {
    public static void main(String[] args) {

// This is where your adjacency matrix goes
        int A[][] = {{0, 1,0,1,1},
                {0, 0,1,1,0},
                {0, 0,0,0,0},
                {0, 0,1,0,0},
                {0, 0,0,1,0}};

        int row = A[0].length;
        int col = A.length;

        int B[][] = new int[row][col];

    }
    public static int[][] nthAdjacencyMatrix(int[][] matrixA, int n) {
// Work goes here
// If done right the 1st Unit Test Should Pass
// The return statement is just there so you can check that the Unit Tests work before
// starting your work
        return  matrixA;
    }
    public static int longestPath(int[][] matrixA) {
// Work goes here
// If done right the 2nd Unit Test Should Pass
// The return statement is just there so you can check that the Unit Tests work before
// starting your work
        return 0;
    }






    public static int[][] multiplyMatrix(int[][] matrixA, int[][] matrixB) {
        int rowA = matrixA.length;
        int colA = matrixA[0].length;
        int rowB = matrixB.length;
        int colB = matrixB[0].length;
        int i, j, k;

        if (rowB != colA) {
            System.out.println("Multiplication Not Possible");
            return(zeroMatrix(rowA, colB));
        }

        int product[][] = new int[rowA][colB];


        for (i = 0; i < rowA; i++) {
            for (j = 0; j < colB; j++) {
                for (k = 0; k < rowB; k++) {
                    product[i][j] += matrixA[i][k] * matrixB[k][j];
                }
            }

        }
        return product;
    }

    public static int[][] zeroMatrix(int row, int col)
    {

        int subrow;
        int subcol;
        int zero[][] = new int [row][col];
        for(subrow=0; subrow<row; subrow++) {
            for (subcol = 0; subcol < col; subcol++) {
                zero[subrow][subcol] = 0;
            }
            return(zero);
        }

        return zero;
    }
    public static void printMatrix(int[][] matrix)
    {
        int row = matrix.length;
        int col = matrix[0].length;
        int subrow;
        int subcol;
        for(subrow=0; subrow<row; subrow++) {
            for (subcol = 0; subcol < col; subcol++) {
                System.out.print(matrix[subrow][subcol]+" ");
            }
            System.out.println();
        }

    }

}