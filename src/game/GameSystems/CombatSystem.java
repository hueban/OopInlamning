package game.GameSystems;


import game.Characters.Hero;
import game.Characters.Monster;

import java.util.Objects;
import java.util.Scanner;
import game.Characters.*;
public class CombatSystem {
    //Handles turn based combat, is called from Java.GameSystems.EncounterManager

    private static CombatSystem Instance;
    private Hero player;
    private Monster enemy;
    private boolean incombat;
    Scanner input = new Scanner(System.in);

    CombatSystem(){

    }
    public void EndCombat(boolean win){
        incombat = false;

        EncounterManager.getInstance().CombatEnded(win);
    }

    public static CombatSystem getInstance(){
        if(Instance==null){
            Instance = new CombatSystem();

        }
        return Instance;
    }

    public void startCombat(Hero p, Monster e){
        this.player = p;
        this.enemy = e;
        incombat = true;

        nextTurn(true);


    }
    private void nextTurn(boolean playerturn) {
        if(incombat) {
            if (playerturn) {

                System.out.println("\nyour Turn");
                player.attack(enemy);
                System.out.println("\n[1] next turn");
                input.next();
                nextTurn(false);


            }
            else {

                System.out.println("\n"+enemy.getMonsterDesc() + "'s turn.");
                enemy.attack(player);

                System.out.println("\n[1] next turn");
                input.next();


                nextTurn(true);
            }
        }
    }







}
