package com.pluralsight;

import java.util.Random;

public class SuperHero extends SuperPerson {

    public SuperHero(String name, int health, int powerLevel){
        //since the parent know what to do
        super(name, health);

        //dealing with the custom hero stuff
        this.experiencePoints = powerLevel;
    }

@Override
public void fight(SuperPerson opponent) {

    //generate a random number of damage to do
    Random rand = new Random();

    //return the whole number between 0 and 101 inclusive of the 0 but not the 101 (0-100)
    int baseDamage = rand.nextInt(101);

    //lets make the total damage interesting by taking into account our exp
    int totalDamage = baseDamage + this.experiencePoints;

    //determine if we hit or miss based on the baseDamage
    if(baseDamage == 0){
        System.out.println(this.getName() + "  Swings heroically and misses");
    }else{
        System.out.println(this.getName() + " lands a super punch on " + opponent.getName() + " and caused " + totalDamage + " damage");

        //
        opponent.takeDamage(totalDamage);
    }




}
}
