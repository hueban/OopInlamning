package game.Characters;

import game.Weapons.Weapon;

public abstract class Character {
    //the basics of a character has hp and damage functions

    protected int health;
    protected int maxhealth;

    public Weapon getWeapon() {
        return weapon;
    }

    protected Weapon weapon;

    public int getHealth(){
        return health;
    }

    public int getMaxhealth(){
        return maxhealth;
    }

    Character(){
        this.health = this.maxhealth;

    }

    //take damage and call death on 0 health
    public void takeDamage(int damage){
        health-=damage;
        if (health<=0){
            onDeath();
        }
    }
    //regenerate and clamp hp to max health
    public void healDamage(int healthgain){
        health = Math.clamp(health+healthgain,0,maxhealth);
    }
    //attack another character


    public abstract void onDeath();




    public abstract void attack(Character target);

}
