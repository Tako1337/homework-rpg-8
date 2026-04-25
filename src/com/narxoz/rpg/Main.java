package com.narxoz.rpg;

import com.narxoz.rpg.combatant.*;
import com.narxoz.rpg.floor.*;
import com.narxoz.rpg.state.*;
import com.narxoz.rpg.tower.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Hero hero1 = new Hero("Arthur", 50, 12, 3);
        Hero hero2 = new Hero("Luna", 40, 15, 2);

        hero2.setState(new PoisonedState(3));

        List<Hero> party = List.of(hero1, hero2);

        List<TowerFloor> floors = List.of(
                new LowerFloor(),
                new TrapFloor(),
                new RestFloor(),
                new LowerFloor()
        );

        TowerRunner runner = new TowerRunner(floors);

        TowerRunResult result = runner.run(party);

        System.out.println("\n===== FINAL RESULT =====");
        System.out.println("Floors cleared: " + result.getFloorsCleared());
        System.out.println("Heroes alive: " + result.getHeroesSurviving());
        System.out.println("Reached top: " + result.isReachedTop());
    }
}