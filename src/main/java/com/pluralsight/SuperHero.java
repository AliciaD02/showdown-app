package com.pluralsight;

import java.util.Random;

public class SuperHero extends Person {
    //uses inheritance from the parent(person)


    public SuperHero(String name, int health, int powerLevel) {
        // when we create a superhero
        // the parent class already knows how to deal with
        // name,health, and experiencePoints
        super(name, health, powerLevel); // as in experiencePoints ( you can choose what to call it but its the same)
        // so we use super to call the parent constructor

    }
    // make its own method to return powerlevel
    public int getPowerLevel() {

        return this.experiencePoints;

    }
    // cool fight to become a better
     // creating a pysomething method
    //override is changing the behavior of the parent
    //has to look like the method from the parent  making the methods look the same or will not work
    @Override
    public void fight(Person opponent) {
        // generate a random number to figure out the base damage I am about to deliver to this opponent
        //generating base damage
        Random randomNumber = new Random();
        int baseDamage = randomNumber.nextInt(101); // this will give me a number between 0 and 100


        // let  take that base damage plus our experience points for the final damage
        int damage = baseDamage + this.getPowerLevel();

        // figure out how we want to deal that damage to the opponent
        // being fair
        if (baseDamage == 0) {
            // if the base damage was 0 then we missed
            System.out.println(this.name + "swings heroically ..... but misses!!!");
        }else {
                System.out.println(this.getName() + " lands a heroic punch on " + opponent.getName() + " dealing " + damage + " total damage ") ;
            // deal the damage if the base damage was not 0
            opponent.takeDamage(damage);
        }

    }
}
