package com.pluralsight;

public class SuperPerson {

    //properties for the class
    protected String name;
    protected int health;
    protected int experiencePoints;


    //constructor to instantiate the properties
    public SuperPerson(String name, int health) {
        this.name = name;
        this.health = health;
    }

    //this determines if the person is alive
    public boolean isAlive(){

        return this.health > 0;

        //if(this.health > 0){
            //return true;
        // }
        // return false;

    }
    //if we take dmg it will lower your health
    public void takeDamage(int amountOfDamage){

        //take the damage hit to the health
        this.health -= amountOfDamage;

        //makes sure if the damage goes below 0 we set it to 0
        if(this.health < 0){
            this.health = 0;
        }
    }
    public void fight(SuperPerson opponent){
        System.out.println(this.getName() + "Is ready to fight: " + opponent.getName());

    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getExperiencePoints() {
        return experiencePoints;
    }

    public void setExperiencePoints(int experiencePoints) {
        this.experiencePoints = experiencePoints;
    }

    //method that allows the SuperPerson to tell us how they are
    public String getStatus(){
        return  this.getName() + " has " + this.getHealth() + " health!";
    }
}
