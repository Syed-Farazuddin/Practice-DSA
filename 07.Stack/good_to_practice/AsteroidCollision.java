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
        summary();
    }
}
