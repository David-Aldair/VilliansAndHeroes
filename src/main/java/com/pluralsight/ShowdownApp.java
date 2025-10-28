package com.pluralsight;

public class ShowdownApp {

    public static void main(String[] args) {

        //creating  super people
        SuperPerson aldair = new SuperPerson("Aldair", 100);
        SuperPerson david = new SuperPerson("David", 100);

        //print out the status of each SuperPerson
        System.out.println(aldair.getStatus());
        System.out.println(david.getStatus());

        //dealing some damage
        aldair.takeDamage(5);
        david.takeDamage(15);

        //printing out the status of each person
        System.out.println(aldair.getStatus());
        System.out.println(david.getStatus());

        if(david.isAlive()){
            System.out.println("David Lives!");
        }else{
            System.out.println("Eric is dead as hell");
        }

        //make these SuperPeople fight each other
        aldair.fight(david);
        david.fight(aldair);

        //create a SuperHero from our class SuperHero that extends SuperPerson
        SuperHero hero1 = new SuperHero("DavidAldair", 100, 25);
        SuperHero hero2 = new SuperHero("AldairDavid", 115, 23);

        System.out.println("After fighting " + hero1.getName() + " has " + hero1.getHealth() + " health");
        System.out.println("After fighting " + hero2.getName() + " has " + hero2.getHealth() + " health");

        hero1.fight(hero2);
        hero2.fight(hero1);


    }
}
