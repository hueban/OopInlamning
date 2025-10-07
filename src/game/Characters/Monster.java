package game.Characters;

import game.GameSystems.CombatSystem;
import game.Weapons.*;

public abstract class Monster extends Character{
    //basic monster class holds monster values.
    protected String monsterDesc;



    protected int goldvalue;

    protected int xpvalue;

    Monster(int maxhealth, String monsterDesccription, int xpvalue, int goldvalue, Weapon weapon){
        this.maxhealth = maxhealth;

        this.health = maxhealth;

        this.monsterDesc =monsterDesccription;

        this.xpvalue =xpvalue;

        this.goldvalue = goldvalue;

        this.weapon = weapon;
    }

    public String getMonsterDesc(){return monsterDesc;}

    public int getXpvalue(){
        return xpvalue;
    }

    public int getGoldvalue(){return goldvalue;}



    public void onDeath(){
        System.out.println(monsterDesc+" Dies. You are victorious");
        CombatSystem.getInstance().EndCombat(true);

    }

    public abstract void attack(Character target);
}
