
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;

public class Tests{
    int A[][] = {{0, 1,0,1,1},
            {0, 0,1,1,0},
            {0, 0,0,0,0},
            {0, 0,1,0,0},
            {0, 0,0,1,0}};

    @Test
    public void nthTest()
    {
        int[][] expectedArray = {{0, 0,2,2,0},
                {0, 0,1,0,0},
                {0, 0,0,0,0},
                {0, 0,0,0,0},
                {0, 0,1,0,0}};;
        int result[][] = Arrays.nthAdjacencyMatrix(A,2);
        Assertions.assertArrayEquals(expectedArray, result);
    }
    @Test
    public void MaxTest()
    {
        int result = Arrays.longestPath(A);
        Assertions.assertEquals(3, result, .001);
    }
}
