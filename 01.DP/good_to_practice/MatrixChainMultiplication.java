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
        check(() -> s.matrixMultiplication(new int[] {3, 4}), 0, "one matrix");
        summary();
    }
}
