package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.*;
import com.narxoz.rpg.state.*;
import java.util.*;

public class TrapFloor extends TowerFloor {

    protected String getFloorName() {
        return "Trap Floor";
    }

    protected void setup(List<Hero> party) {
        System.out.println("Traps activated!");
    }

    protected FloorResult resolveChallenge(List<Hero> party) {
        for (Hero hero : party) {
            hero.takeDamage(5);
            hero.setState(new PoisonedState(2));
        }
        return new FloorResult(true, 5, "Trap triggered");
    }

    protected void awardLoot(List<Hero> party, FloorResult result) {
        System.out.println("No loot here.");
    }
}