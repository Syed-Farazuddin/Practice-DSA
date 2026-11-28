package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 2 · Asteroid Collision · Medium
 * https://leetcode.com/problems/asteroid-collision/
 *
 * Positive asteroids move right, negative left, same speed. On collision the smaller explodes
 * (both if equal). Return the state after all collisions.
 *
 * Example 1:
 *   Input:  asteroids = [5,10,-5]
 *   Output: [5,10]
 *   Why:    10 and -5 collide; 10 survives. 5 and 10 move the same way.
 *
 * Example 2:
 *   Input:  asteroids = [10,2,-5]
 *   Output: [10]
 *   Why:    -5 destroys 2, then loses to 10.
 *
 * Constraints:
 *   - 2 <= asteroids.length <= 10^4
 *   - -1000 <= asteroids[i] <= 1000, never 0
 *
 * Hint (only after 25 min stuck): Stack; a negative asteroid keeps destroying smaller positive
 * tops.
 */
public class AsteroidCollision {

    public int[] asteroidCollision(int[] asteroids) {
        // TODO
        return new int[0];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new AsteroidCollision();
        check(() -> s.asteroidCollision(new int[] {5, 10, -5}), new int[] {5, 10}, "-5 explodes");
        check(() -> s.asteroidCollision(new int[] {8, -8}), new int[] {}, "both explode");
        check(() -> s.asteroidCollision(new int[] {10, 2, -5}), new int[] {10}, "chain");
        check(() -> s.asteroidCollision(new int[] {-2, -1, 1, 2}), new int[] {-2, -1, 1, 2}, "moving apart: no collisions");
        check(() -> s.asteroidCollision(new int[] {1, -2}), new int[] {-2}, "left-mover wins");
        check(() -> s.asteroidCollision(new int[] {-2, 1}), new int[] {-2, 1}, "already apart");
        check(() -> s.asteroidCollision(new int[] {1, 2, 3, -10}), new int[] {-10}, "one big left-mover destroys everything");
        check(() -> s.asteroidCollision(new int[] {5, -5, 5, -5}), new int[] {}, "pairs cancel");
        check(() -> s.asteroidCollision(new int[] {3, 5, -6, 2, -1, 4}), new int[] {-6, 2, 4}, "[3,5,-6,2,-1,4] → [-6,2,4]");
        check(() -> s.asteroidCollision(new int[] {1, -1, -2, -2}), new int[] {-2, -2}, "[1,-1,-2,-2]");
        check(() -> s.asteroidCollision(new int[] {-1000, 1000}), new int[] {-1000, 1000}, "extreme values");
        check(() -> s.asteroidCollision(java.util.stream.IntStream.range(0, 10000).map(i -> i % 2 == 0 ? 1 : -1).toArray()),
                new int[] {}, "10000 alternating → all cancel");
        summary();
    }
}
