package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 1 · Matrix Chain Multiplication · Hard
 * https://www.geeksforgeeks.org/problems/matrix-chain-multiplication0303/1
 *
 * arr describes n-1 matrices: matrix i has size arr[i-1] x arr[i]. Return the minimum number of
 * scalar multiplications needed to multiply them all.
 *
 * Example 1:
 *   Input:  arr = [2,1,3,4]
 *   Output: 20
 *   Why:    Matrices 2x1, 1x3, 3x4. (A(BC)) costs 1·3·4 + 2·1·4 = 20.
 *
 * Constraints:
 *   - 2 <= arr.length <= 100
 *   - 1 <= arr[i] <= 200
 *
 * Hint (only after 25 min stuck): The classic partition DP: f(i, j) = min over k of f(i, k) +
 * f(k+1, j) + arr[i-1] * arr[k] * arr[j].
 */
public class MatrixChainMultiplication {

    public int matrixMultiplication(int[] arr) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new MatrixChainMultiplication();
        check(() -> s.matrixMultiplication(new int[] {2, 1, 3, 4}), 20, "[2,1,3,4]");
        check(() -> s.matrixMultiplication(new int[] {1, 2, 3, 4, 3}), 30, "[1,2,3,4,3]");
        check(() -> s.matrixMultiplication(new int[] {3, 4}), 0, "one matrix: nothing to multiply");
        check(() -> s.matrixMultiplication(new int[] {10, 20, 30}), 6000, "two matrices: only one way");
        check(() -> s.matrixMultiplication(new int[] {10, 30, 5, 60}), 4500, "[10,30,5,60] → 4500");
        check(() -> s.matrixMultiplication(new int[] {40, 20, 30, 10, 30}), 26000, "[40,20,30,10,30] → 26000");
        check(() -> s.matrixMultiplication(new int[] {1, 1, 1, 1, 1}), 3, "all 1 x 1");
        check(() -> s.matrixMultiplication(new int[] {5, 10, 3, 12, 5, 50, 6}), 2010, "6 matrices");
        check(() -> s.matrixMultiplication(new int[] {200, 1, 200, 1, 200}), 40400, "order changes the cost a lot");
        check(() -> s.matrixMultiplication(rand(100, 1, 200, 4)), 978554, "99 matrices (needs interval DP)");
        summary();
    }
}
