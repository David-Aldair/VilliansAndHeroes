package com.pluralsight;

import java.util.Scanner;

public class ShowdownApp {

    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" WELCOME TO THE ULTIMATE SHOWDOWN");
        System.out.println("==================================");

        System.out.println("\nWE WILL HAVE ALDAIR VS DAVID TONIGHT!!");

        //instantiating the superhero and supervillain
        SuperHero hero = new SuperHero("Aldair", 100, 2);
        SuperVillain villain = new SuperVillain("David", 250, 5);

        //starting the fight
        while(hero.isAlive() && villain.isAlive()){

            //hero attacking the villain
            hero.fight(villain);
            System.out.println();
            System.out.println(hero.getName() + " Health:" + villain.getHealth());
            System.out.println();

            if(!villain.isAlive()){
                System.out.println(villain.getName() + "Health:" + hero.getHealth());
                System.out.println();
            }
        }
        if (!hero.isAlive()) {
            System.out.println(hero.getName() + " wins!");
        } else {
            System.out.println(villain.getName() + " triumphs!");
        }




    }
}
