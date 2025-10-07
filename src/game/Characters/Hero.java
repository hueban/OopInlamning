package game.Characters;

import game.GameSystems.CombatSystem;
import game.Weapons.Sword;
import game.Weapons.Weapon;

public class Hero extends Character{
    //player character, tracks player's stats and economy


    private int level=1;
    private int xp=0;
    private int gold=0;

    public Hero(){
        weapon = new Sword();
        this.health =40;
        this.maxhealth = health;
    }

    public int getXp(){
        return xp;
    }

    public int getLevel() {return level;}

    @Override
    public void onDeath() {
        //end game on death
        System.out.println("You died! you lose the game");
        System.out.println("");
        System.out.println("");
        System.out.println("");
        CombatSystem.getInstance().EndCombat(false);
    }

    public void gainXp(int xpgain){
        //give player xp and check for level up
        xp +=xpgain;
        if(xp>=100){
            levelUp();
        }
    }
    public void gainGold(int goldgain){
        gold +=goldgain;
    }
    public void loseGold(int goldloss){
        gold -=goldloss;
    }
    public void equipWeapon(Weapon newweapon){
        weapon = newweapon;
    }

    private void levelUp(){
        //level up, increase max health and check for win
        level+=1;
        xp-=100;
        maxhealth+=20;
        health = maxhealth;
        System.out.println("\nYou leveled up! You are now level "+level+".\nYour maximum health is now "+maxhealth+" and you deal "+level+" extra damage. \nAll damage has been healed\n" );
        if(level>=10){
            //trigger win condition
            System.out.println(" ....................................................................... \n" +
                    ".-------------------------------------==-----------------=--------------.\n" +
                    ".-----------------=------------------====---------------===-------------.\n" +
                    ".----------------====---------------======-------------====-------------.\n" +
                    ".-----------------====--------------======------------=====-------------.\n" +
                    ".-----------------=====-------------======-----------======-------------.\n" +
                    ".-----------------======-----------========---------=======-------------.\n" +
                    ".----------------========---------=========--------========-------------.\n" +
                    ".----------------=========--------==========------=========-------------.\n" +
                    ".----------------==========------===========-----==========-------------.\n" +
                    ".----------------===========-----============---===========-------------.\n" +
                    ".----------------============----============--============-------------.\n" +
                    ".----------------=============--=============-=============-------------.\n" +
                    ".----------------==========================================-------------.\n" +
                    ".----------------==========================================-------------.\n" +
                    ".----------------=========================================--------------.\n" +
                    ".---------------==========================================--------------.\n" +
                    ".---------------==========================================--------------.\n" +
                    ".---------------==========================================--------------.\n" +
                    ".---------------==========================================--------------.\n" +
                    ".---------------===========================================-------------.\n" +
                    ".--------------============================================-------------.\n" +
                    ".--------------============================================-------------.\n" +
                    ".--------------============================================-------------.\n" +
                    ".--------------=============================================------------.\n" +
                    ".-------------------------------============================------------.\n" +
                    ".-----------------------------------------------========----------------.\n" +
                    ".-----------------------------------------------------------------------.\n" +
                    " ....................................................................... ");
            System.out.println("You reached max level! you win the game!");
            CombatSystem.getInstance().EndCombat(true);
            System.exit(2);
        }
    }



    @Override
    public void attack(Character target) {
        //attack monster deals damage based on hero's weapon
        Monster enemy = (Monster) target;

        System.out.println("you "+weapon.getActionDesc()+" at the "+enemy.monsterDesc+" with your "+weapon.getWeaponDesc()+"!");

        System.out.println("you deal "+ (weapon.getDamage()+level)+" damage to it. it has "+ (target.health-weapon.getDamage()-level)+"/"+target.maxhealth+" health left");

        target.takeDamage(weapon.getDamage()+level);
    }


    public int getGold() {
        return gold;
    }


}
