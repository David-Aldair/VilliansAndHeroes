package com.pluralsight;

import java.util.Random;

public class SuperVillain extends SuperPerson {

    public SuperVillain(String name, int health, int evilLevel){

        super(name, health);

        this.experiencePoints = evilLevel;
    }

@Override
    public void fight(SuperPerson opponent){

    //generate a random number of damage to do
    Random rand = new Random();

    //return the whole number between 0 and 501 inclusive of the 0 but not the 501 (0-500)
    int baseDamage = rand.nextInt(101);

    //lets make the total damage interesting by taking into account our evilLevel
    int totalDamage = baseDamage + this.experiencePoints;

    //determine if we hit or miss based on the baseDamage
    if(baseDamage == 0){
        System.out.println(this.getName() + "  Swings menancingly and misses");
    }else{
        System.out.println(this.getName() + " lands a evil punch on " + opponent.getName() + " and caused " + totalDamage + " damage");

        opponent.takeDamage(totalDamage);
    }



}


}
