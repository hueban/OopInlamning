package game.GameSystems;

import game.Characters.Hero;

import game.Weapons.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ShopSystem {
    private static ShopSystem Instance;
    private ArrayList <Weapon> weaponList = new ArrayList<Weapon>();
    private HealingPotion potion = new HealingPotion();
    ShopSystem(){
        weaponList.add(new Spear());
        weaponList.add(new Club());
        weaponList.add(new LongSword());

    }

    public static ShopSystem getInstance(){
        if(Instance==null){
            Instance = new ShopSystem();

        }
        return Instance;
    }

    public void ShopMenuInit(Hero player){

        //shop menu. lets player buy items
        System.out.println("                                                   .::..                                  \n" +
                " ------------------------------:::-----:.  -@@@@@@@@%%@@@@@@@@@@@@@@@@@@@@@@@@*:  .:----- \n" +
                " -----------------------:. ..:.*@-.:   +@@@@#-    ........                 :+#@@@@@.:---- \n" +
                " ----------------------:#@%%*-.=@+.:%@@#:     .::---------------------@@.---:..   @@:---- \n" +
                " ----------------------@@@@@@@@@@@@@@@@@@@@@@@@#-.     .:------------ @@ -------. @@:---- \n" +
                " ----------------------.  ::::: =@.          -*@@@@@@@@@+:            @=        %@@=.---- \n" +
                " -------------------------::::::=@#:---------::.      -#@@@@@@@@@@@@@@@@@@@@@@@@@  .----- \n" +
                " -------------------------------:..--------------------:.                       .:------- \n" +
                " ------:. :.:---------------------------------------------------------------------------- \n" +
                " ----:..#@@@.:..:.----------------------------------------------------------------------- \n" +
                " -----@@@@@@.-@@@*.-----------:::-------------------------------------------------------- \n" +
                " ----:*=#@.. #@@@@ ---------. .*+:------------------------------------------------------- \n" +
                " -----: @@ -.+@@@@.-------: %@@@@:----:::------=----------------------------------------- \n" +
                " -----.*@*.-.#@-.:.------: @@. @@-----%%..:::::---. -:----------------------------------- \n" +
                " ----:.@@ -:=@#.:-------: @@. @@=:---:*@@#*%%%+.  +@@:----------------------------------- \n" +
                " ----.#@::-.#@=:-------: @@. @@=.---- :@@*%+++#@@@@@+.----------------------------------- \n" +
                " ----.@@ -::@%.-------::@@. @@=.-----=@. :+      -@-.------------------------------------ \n" +
                " ----.@@.-:@@-:-------:@@  @@:.-------@@# .*@@@@##@-------.  .--------------------------- \n" +
                " ---::@%.:.@% -------.+@= @@:.----=--:  :@@@@@@@@@-.=----.=@@+:-------------------------- \n" +
                " ---:-@#: @@::... :-:.@@ #@-.-----=---:.%@      :@:.:---:+@@@@.:----:     .:------------- \n" +
                " ---.*@:  @@ :#@@@:  %@-+@#.-------=-:=@@@::---:#@@@:-=--@@ :@#:---:.@@@@@*:  :---------- \n" +
                " .. :@%  @@   -@%+@@@@.+@= :----------@+ @+:----@# @@:-::@* -@*:--.-@@@@@@@@@@-.--------- \n" +
                "#@@@@@@@@@@@@@@@@@@@@*@@+::::....       %%       %# .   :@= +@    :@@@@@@@@@@@@:          \n" +
                "        @%     ..--=+*%@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\n" +
                " ------ @@ ------::::...     .@:                            +@   @@@@@@@@@@@@@@@#:-.=@+ . \n" +
                " ------ @@ -----------------:+@+:--------------------------:-@# :@@@@@@@@@@@@@@@@ :.-@*.- \n" +
                " ------ @@ -----------------:*@-:---------------------------.@@ :@@@@@@@@@@@@@@@@ -:-@#.- \n" +
                " -----:.@%.-----------------.@@:----------------------------.@@ .@@@@@@@@@@@@@@@@.-:-@#.- \n" +
                " -----:+@-:-----------------.@@.---------------------------:.@@ .@@@@@@@@@@@@@@@.:-:=@*.- \n" +
                " -----.*@.:-----------------.@@.---------------------------:=@+.=@@@@@@@@@@@@@#.:--:=@*.- \n" +
                " -----.*@.:-----------------.@@ ---------------------------.+@::.:@@@@@@@@@@@@::---:=@#.- \n" +
                " -----.*@.:-----------------.@@ ---------------------------.*@.--.=@@@@@@@@@#.:-----:@@-- \n" +
                " -----.*@:------------------.@@ ---------------------------.*@.---.+@@@@@@@# :------.#@-: \n" +
                " -----.*@.-----------------: @@.---------------------------.#@.----.#@@@@@% :-------.#@-: \n" +
                " ----- @@ -----------------.@@#.--------------------------- @@ ----: +@@@* :--------.%@-: \n" +
                "       @%                   *@                              #@                       #@   ");
        System.out.println("///////////Welcome/to//////////");
        System.out.println("///////////Goblin/Mart/////////");
        System.out.println("You have "+player.getGold()+" gold and "+player.getHealth()+ "/"+player.getMaxhealth()+ " hp");
        System.out.println("The wares offered in the shop are: ");

        Scanner input =new Scanner(System.in);
        int index=0;
        //display each weapon from weaponList
        for (Weapon weapon : weaponList) {
            index++;
            System.out.println("["+index+"] a "+ weapon.getWeaponDesc()+ ". It costs "+ weapon.getCost() +"g and does "+ weapon.getDamage()+" base dmg");
        }

        //custom display for potion and exit
        index++;
        System.out.println("["+index+"] a healing potion. It costs "+potion.getCost()+"g and heals 20hp.");
        index++;
        System.out.println("["+index+"] exit the shop" );

        int select= input.nextInt();
        System.out.println(select);
        //if select is less than potion index try to purchase item from weaponlist
        if(select <= index-2){


            if(weaponList.get(select-1).canAfford(player.getGold())&& player.getWeapon().getClass()!=weaponList.get(select-1).getClass()){

                weaponList.get(select-1).purchase(player);

                System.out.println("You buy a "+weaponList.get(select-1).getWeaponDesc()+"\n");

                ShopMenuInit(player);
            }
            //if player already owns weapon prevent needless purchase
            else if(player.getWeapon().getClass()==weaponList.get(select-1).getClass()){

                System.out.println("you already have a "+player.getWeapon().getWeaponDesc()+".\n");

                ShopMenuInit(player);
            }
            //player cant afford weapon:
            else {
                System.out.println("you cannot afford that item\n");

                ShopMenuInit(player);
            }
        }
        //if select is potion index try to buy potion
        if (select==index-1){
            if(potion.canAfford(player.getGold())){

                potion.purchase(player);

                System.out.println("You buy a potion. You now have "+player.getHealth()+"/"+player.getMaxhealth()+" hp.\n" );

                ShopMenuInit(player);
            }
            else {

                System.out.println("you cannot afford that item\n");

                ShopMenuInit(player);
            }
        }
        //exit shop
        if(select >= index){
            MainMenu.getInstance().MainMenuInit(false);
        }


    }



}
