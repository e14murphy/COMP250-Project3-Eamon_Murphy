import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;

public class Tests{
    int A[][] = {{0, 1, 1, 1, 0, 0, 0, 0},
            {0, 0, 1, 1, 0, 0, 0, 0},
            {0, 0, 0, 0, 1, 1, 0, 0},
            {0, 0, 0, 0, 1, 0, 1, 0},
            {0, 0, 0, 0, 0, 1, 0, 1},
            {0, 0, 0, 0, 0, 0, 0, 1},
            {0, 0, 0, 0, 0, 0, 0, 1},
            {0, 0, 0, 0, 0, 0, 0, 0}};

    @Test
    public void nthTest()
    {
        //In the original code, this is the square of the test matrix A
        //Squared my adjacency matrix with an online calculator and replaced the initial so the test functions
        int[][] expectedArray = {{0, 0, 1, 1, 2, 1, 1, 0},
                {0, 0, 0, 0, 2, 1, 1, 0},
                {0, 0, 0, 0, 0, 1, 0, 2},
                {0, 0, 0, 0, 0, 1, 0, 2},
                {0, 0, 0, 0, 0, 0, 0, 1},
                {0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0}};

        //Squares my matrix and compares to expectedArray
        int result[][] = Arrays.nthAdjacencyMatrix(A,2);
        Assertions.assertArrayEquals(expectedArray, result);
    }
    @Test
    public void MaxTest()
    {
        int result = Arrays.longestPath(A);
        //The longest possible path in the provided graph is 5 edges long, thus the expected value below is changed to 5
        //The longest path can be confirmed visually. Starting from 1, you can travel to 2, then 3 or 4, then 5, 6, 8
        Assertions.assertEquals(5, result, .001);
    }
}