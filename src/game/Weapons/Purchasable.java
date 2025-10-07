package game.Weapons;
import game.Characters.*;
public interface Purchasable {
    void purchase(Hero player);
    int getCost();
    boolean canAfford(int gold);

}
