package com.narxoz.rpg.combatant;

import com.narxoz.rpg.state.*;

public class Hero {

    private final String name;
    private int hp;
    private final int maxHp;
    private final int attackPower;
    private final int defense;

    private HeroState state;

    public Hero(String name, int hp, int attackPower, int defense) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.attackPower = attackPower;
        this.defense = defense;
        this.state = new NormalState();
    }

    public void setState(HeroState newState) {
        this.state = newState;
        System.out.println(name + " is now " + newState.getName());
    }

    public void startTurn() {
        state.onTurnStart(this);
    }

    public void endTurn() {
        state.onTurnEnd(this);
    }

    public boolean canAct() {
        return state.canAct();
    }

    public int dealDamage() {
        return state.modifyOutgoingDamage(attackPower);
    }

    public void takeDamage(int amount) {
        int damage = Math.max(1, amount - defense);
        damage = state.modifyIncomingDamage(damage);
        hp = Math.max(0, hp - damage);

        System.out.println(name + " takes " + damage + " damage. HP: " + hp);

        if (hp < maxHp / 3 && !(state instanceof BerserkState)) {
            setState(new BerserkState());
        }
    }

    public void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
    }

    public boolean isAlive() { return hp > 0; }
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
}