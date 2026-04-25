package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.*;
import java.util.*;

public class RestFloor extends TowerFloor {

    protected String getFloorName() {
        return "Rest Floor";
    }

    protected void setup(List<Hero> party) {}

    protected FloorResult resolveChallenge(List<Hero> party) {
        for (Hero hero : party) {
            hero.heal(10);
            System.out.println(hero.getName() + " heals 10 HP");
        }
        return new FloorResult(true, 0, "Rest done");
    }

    protected boolean shouldAwardLoot(FloorResult result) {
        return false;
    }

    protected void awardLoot(List<Hero> party, FloorResult result) {}
}