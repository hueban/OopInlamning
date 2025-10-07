package game;

import game.GameSystems.MainMenu;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        MainMenu menu = MainMenu.getInstance();
        menu.MainMenuInit(true);
        
    }
}