package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;

public class PoisonedState implements HeroState {

    private int turns;

    public PoisonedState(int turns) {
        this.turns = turns;
    }

    public String getName() { return "Poisoned"; }

    public int modifyOutgoingDamage(int basePower) {
        return (int)(basePower * 0.8);
    }

    public int modifyIncomingDamage(int rawDamage) {
        return rawDamage + 2;
    }

    public void onTurnStart(Hero hero) {
        hero.takeDamage(3);
        System.out.println(hero.getName() + " takes poison damage!");
    }

    public void onTurnEnd(Hero hero) {
        turns--;
        if (turns <= 0) {
            hero.setState(new NormalState());
            System.out.println(hero.getName() + " is no longer poisoned.");
        }
    }

    public boolean canAct() { return true; }
}