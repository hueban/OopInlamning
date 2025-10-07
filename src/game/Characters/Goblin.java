package game.Characters;

import game.Weapons.Spear;

public class Goblin extends Monster {
    //basic enemy. attacks player in the dungeon

    public Goblin(){
        super(20,"goblin",35,15,new Spear());
    }

    @Override
    public void attack(Character target) {


        System.out.println("goblin "+weapon.getActionDesc()+"s at you with a "+weapon.getWeaponDesc()+"! You take "+weapon.getDamage()+" damage. You have "+(target.getHealth()-weapon.getDamage())+"/"+target.getMaxhealth()+" hp left" );
        target.takeDamage(weapon.getDamage());


    }


}
