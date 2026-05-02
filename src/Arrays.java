public class Arrays {
    public static void main(String[] args) {

// This is where your adjacency matrix goes
        int A[][] = {{0, 1, 1, 1, 0, 0, 0, 0},
                {0, 0, 1, 1, 0, 0, 0, 0},
                {0, 0, 0, 0, 1, 1, 0, 0},
                {0, 0, 0, 0, 1, 0, 1, 0},
                {0, 0, 0, 0, 0, 1, 0, 1},
                {0, 0, 0, 0, 0, 0, 0, 1},
                {0, 0, 0, 0, 0, 0, 0, 1},
                {0, 0, 0, 0, 0, 0, 0, 0}};

        int row = A[0].length;
        int col = A.length;

    }
    public static int[][] nthAdjacencyMatrix(int[][] matrixA, int n)
    {
        // Work goes here
        // If done right the 1st Unit Test Should Pass
        // The return statement is just there so you can check that the Unit Tests work before
        // starting your work

        //To get any adjacency matrix to the nth power, simply multiply it by itself n-1 times
        //I accomplish this using a loop and the provided multiplyMatrix() method
        //making a copy of matrixA to use as a multiplier, as matrixA itself will change with each iteration of the loop
        int[][] matrixB = matrixA;

        for(int iteration = 1; iteration < n; iteration++)
        {
            matrixA = multiplyMatrix(matrixA, matrixB);
        }
        return  matrixA;
    }
    //Now that I have finished, I just realized I had access to a method to create a zero matrix to check against which
    //I could have used here, but I don't feel like redoing all this
    public static int longestPath(int[][] matrixA)
    {
        // Work goes here
        // If done right the 2nd Unit Test Should Pass
        // The return statement is just there so you can check that the Unit Tests work before
        // starting your work

        //Exponentiating an adjacency matrix to a power n gives a representation of all walks of length n,
        //where each entry is the number of walks from the node of the row to the node of the column.
        //Therefor, to find the longest path in a graph, we can exponentiate a matrix iteratively until there is no
        //nonzero entry left. From there, n-1 gives the longest possible path, and exponentiating the matrix
        //to n-1 would show how many max length paths exist and between which nodes.
        int n = 0;
        //getting a copy of the input matrix since matrixA will be changing with each iteration
        int[][] matrixB = matrixA;
        boolean not_all_zero = true;
        boolean has_unlimited_path = false;
        while(not_all_zero && !has_unlimited_path)
        {
            n++;
            not_all_zero = false;
            for (int row = matrixA.length - 1; row >= 0; row--)
            {
                //technically unnecessary to do matrixA[0].length over just matrixA.length as they will always be the same,
                //but I prefer the practice for working with nonsquare 2d arrays
                for (int column = matrixA[0].length - 1; column >= 0; column--)
                {
                    //scans for if a nonzero entry is detected
                    //again for the next n degree
                    if (matrixA[row][column] != 0)
                    {
                        not_all_zero = true;
                        //exits the matrix scanning for if a nonzero entry is detected on the diagonal, which is indicative
                        //of a limitless length path being possible
                        if (row == column)
                        {
                            System.out.println("This graph for this adjacency matrix has a limitless length path");
                            has_unlimited_path = true;
                            n++;
                            break;
                        }
                    }
                }
                if(has_unlimited_path)
                {
                    break;
                }
            }
            matrixA = multiplyMatrix(matrixA, matrixB);
        }

        //replaced 0 with n-1 so the test method MaxTest() Tests can take in n-1, which it will compare to the expected value
        return n-1;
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