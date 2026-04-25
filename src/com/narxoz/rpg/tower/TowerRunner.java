package com.narxoz.rpg.tower;

import com.narxoz.rpg.floor.*;
import com.narxoz.rpg.combatant.*;
import java.util.*;

public class TowerRunner {

    private final List<TowerFloor> floors;

    public TowerRunner(List<TowerFloor> floors) {
        this.floors = floors;
    }

    public TowerRunResult run(List<Hero> party) {

        int cleared = 0;

        for (TowerFloor floor : floors) {

            FloorResult result = floor.explore(party);

            if (!result.isCleared() || party.stream().noneMatch(Hero::isAlive)) {
                break;
            }

            cleared++;
        }

        int alive = (int) party.stream().filter(Hero::isAlive).count();

        return new TowerRunResult(cleared, alive, cleared == floors.size());
    }
}