package game.Weapons;

import game.Characters.Hero;

public abstract class Weapon implements Purchasable{
    //abstract class for weapons holds data for damage cost and text descriptions
    protected int damage;

    protected int cost;

    protected String weaponDesc;

    protected String actionDesc;

    public String getWeaponDesc() {
        return weaponDesc;
    }

    public String getActionDesc() {
        return actionDesc;
    }



    Weapon(int d /*damage*/, int c /*cost*/, String wd /*weapon description*/, String ad /*action description*/){
        damage =d;
        cost = c;
        weaponDesc =wd;
        actionDesc = ad;
    }

    public int getDamage(){
        return damage;
    }

    @Override
    public void purchase(Hero player) {

        player.equipWeapon(this);
        player.loseGold(cost);
    }

    public int getCost() {
        return cost;
    }

    @Override
    public boolean canAfford(int gold) {
        return gold >=cost;
    }
}
