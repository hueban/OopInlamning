package game.GameSystems;

import game.Characters.Hero;

import java.util.Scanner;

public class MainMenu {
    private String playername;
    private static MainMenu Instance;
    private final EncounterManager EncounnterMan = EncounterManager.getInstance();
    MainMenu(){

    }

    public static MainMenu getInstance(){
        if(Instance==null){
            Instance = new MainMenu();

        }
        return Instance;
    }

    private void StartGame(){
        EncounnterMan.StartGame();
    }

    public void MainMenuInit(boolean firstinit){
        Scanner input = new Scanner(System.in);
        if(firstinit){
            System.out.println("Welcome to goblin dungeon.");
            System.out.println("Choose the name of your hero:");
            playername = input.next();
            System.out.println("Hello "+playername+" you are a level 1 hero equipped with a sword. Reach level 10 to win the game.");
        }
        System.out.println("///////////////////////////////");
        System.out.println("///////Goblin////Dungeon///////");
        System.out.println("[1] venture into the dungeon");
        System.out.println("[2] character profile");
        System.out.println("[3] shop");
        System.out.println("[4] exit game");
        String selection = input.next();


        switch (selection){
            case "1":
                EncounnterMan.StartGame();
                input.close();
                break;
            case "2":
                Hero player = EncounnterMan.getPlayer();
                System.out.println(playername+" is a level "+player.getLevel()+" hero.");
                System.out.println("they have "+player.getHealth()+"/"+player.getMaxhealth()+" hp left.");
                System.out.println("they have "+player.getXp()+"/100 xp required for level up.");
                System.out.println("they have "+player.getGold()+" gold to their name.");
                System.out.println("they are equipped with a "+player.getWeapon().getWeaponDesc()+". It deals "+player.getWeapon().getDamage()+" base dmg +"+player.getLevel()+" lvl dmg");
                System.out.println("\n[1] back to main menu.");
                input.next();
                MainMenuInit(false);
                break;
            case "3":
                ShopSystem.getInstance().ShopMenuInit(EncounnterMan.getPlayer());
                break;
            case "4":
                break;
            default:
                System.out.println("incorrect input.");

                MainMenuInit(false);
        }

    }

}
