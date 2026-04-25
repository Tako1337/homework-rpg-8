package com.narxoz.rpg.state;

import com.narxoz.rpg.combatant.Hero;

public class StunnedState implements HeroState {

    private int turns;

    public StunnedState(int turns) {
        this.turns = turns;
    }

    public String getName() { return "Stunned"; }

    public int modifyOutgoingDamage(int basePower) { return 0; }

    public int modifyIncomingDamage(int rawDamage) { return rawDamage; }

    public void onTurnStart(Hero hero) {
        System.out.println(hero.getName() + " is stunned!");
    }

    public void onTurnEnd(Hero hero) {
        turns--;
        if (turns <= 0) {
            hero.setState(new NormalState());
            System.out.println(hero.getName() + " recovered from stun.");
        }
    }

    public boolean canAct() { return false; }
}