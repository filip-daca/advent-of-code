package solutions.season2015;

import solutions.Solution;

import java.util.Scanner;


public class Day22b implements Solution {

    // mana, turns, damage, heal, armor, mana
    private final int[][] spells = new int[][]{
            {53, 1, 4, 0, 0, 0},
            {73, 1, 2, 2, 0, 0},
            {113, 6, 0, 0, 7, 0},
            {173, 6, 3, 0, 0, 0},
            {229, 5, 0, 0, 0, 101}
    };

    private final int HP = 50;
    private final int ARMOR = 0;
    private final int MANA = 500;
    private final int BOSS_HP = 51;
    private final int BOSS_DAMAGE = 9;


    private int turn(int hp, int armor, int mana, int bossHp, int bossDamage, boolean playerTurn, int manaCost, int[] effects) {
        if (playerTurn) {
            hp--;
            if (hp <= 0) {
                return Integer.MAX_VALUE;
            }
        }

        for (int i = 0; i < effects.length; ++i) {
            if (effects[i] > 0) {
                effects[i]--;

                bossHp -= spells[i][2];
                hp += spells[i][3];
                armor += spells[i][4];
                mana += spells[i][5];
            }
        }

        if (bossHp <= 0) {
            return manaCost;
        }

        if (playerTurn) {
            int minManaCost = Integer.MAX_VALUE;
            for (int i = 0; i < spells.length; ++i) {
                if (effects[i] == 0 && mana >= spells[i][0]) {
                    int[] newEffects = effects.clone();
                    newEffects[i] = spells[i][1];
                    minManaCost = Math.min(minManaCost, turn(hp, ARMOR, mana - spells[i][0], bossHp, bossDamage, false, manaCost + spells[i][0], newEffects));
                }
            }
            return minManaCost;
        } else {
            hp -= Math.max(bossDamage - armor, 1);
            if (hp <= 0) {
                return Integer.MAX_VALUE;
            }
            return turn(hp, ARMOR, mana, bossHp, bossDamage, true, manaCost, effects);
        }
    }

    @Override
    public String solve(Scanner sc) {
        return turn(HP, ARMOR, MANA, BOSS_HP, BOSS_DAMAGE, true, 0, new int[spells.length]) + "";
    }
}
