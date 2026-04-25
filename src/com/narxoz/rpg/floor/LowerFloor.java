package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.*;
import java.util.*;

public class LowerFloor extends TowerFloor {

    private Monster monster;

    protected String getFloorName() {
        return "Lower Floor (Skeleton)";
    }

    protected void setup(List<Hero> party) {
        monster = new Monster("Skeleton", 40, 10);
        System.out.println("A Skeleton appears!");
    }

    protected FloorResult resolveChallenge(List<Hero> party) {

        while (monster.isAlive() && party.stream().anyMatch(Hero::isAlive)) {

            for (Hero hero : party) {
                if (!hero.isAlive()) continue;

                hero.startTurn();

                if (hero.canAct()) {
                    int dmg = hero.dealDamage();
                    monster.takeDamage(dmg);
                    System.out.println(hero.getName() + " deals " + dmg);
                }

                hero.endTurn();
            }

            for (Hero hero : party) {
                if (hero.isAlive()) {
                    monster.attack(hero);
                }
            }
        }

        return new FloorResult(!monster.isAlive(), 0, "Combat ended");
    }

    protected void awardLoot(List<Hero> party, FloorResult result) {
        for (Hero hero : party) {
            hero.heal(5);
        }
        System.out.println("Party healed +5 HP");
    }
}