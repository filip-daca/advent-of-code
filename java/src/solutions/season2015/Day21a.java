package solutions.season2015;

import solutions.Solution;

import java.util.Scanner;


public class Day21a implements Solution {

    private final int[][] weapons = new int[][]{
            {8, 4, 0},
            {10, 5, 0},
            {25, 6, 0},
            {40, 7, 0},
            {74, 8, 0}
    };

    private final int[][] armors = new int[][]{
            {0, 0, 0},
            {13, 0, 1},
            {31, 0, 2},
            {53, 0, 3},
            {75, 0, 4},
            {102, 0, 5}
    };

    private final int[][] rings = new int[][]{
            {0, 0, 0},
            {0, 0, 0},
            {25, 1, 0},
            {50, 2, 0},
            {100, 3, 0},
            {20, 0, 1},
            {40, 0, 2},
            {80, 0, 3}
    };

    private final int HP = 100;
    private final int BOSS_HP = 109;
    private final int BOSS_DAMAGE = 8;
    private final int BOSS_ARMOR = 2;

    @Override
    public String solve(Scanner sc) {

        int minCost = Integer.MAX_VALUE;
        for (int w = 0; w < weapons.length; ++w) {
            for (int a = 0; a < armors.length; ++a) {
                for (int rl = 0; rl < rings.length; ++rl) {
                    for (int rr = 0; rr < rings.length; ++rr) {
                        if (rr == rl) {
                            continue;
                        }
                        int cost = weapons[w][0] + armors[a][0] + rings[rl][0] + rings[rr][0];
                        int damage = weapons[w][1] + armors[a][1] + rings[rl][1] + rings[rr][1];
                        int armor = weapons[w][2] + armors[a][2] + rings[rl][2] + rings[rr][2];

                        int hp = HP;
                        int bossHp = BOSS_HP;
                        while (bossHp > 0 && hp > 0) {
                            bossHp -= Math.max(damage - BOSS_ARMOR, 1);
                            hp -= Math.max(BOSS_DAMAGE - armor, 1);
                        }
                        if (bossHp <= 0) {
                            minCost = Math.min(cost, minCost);
                        }
                    }
                }
            }
        }

        return minCost + "";
    }
}
