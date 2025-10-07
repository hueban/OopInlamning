package game.Weapons;

import game.Characters.Hero;

public class HealingPotion implements Purchasable{

    @Override
    public void purchase(Hero player) {
        player.healDamage(20);
        player.loseGold(10);
    }

    @Override
    public int getCost() {
        return 10;
    }

    @Override
    public boolean canAfford(int gold) {
        return gold>=10;
    }
}
