package com.pluralsight;

  //public class superVillain {

import java.util.Random;

// in order to add a child you need to extend the family
    public class SuperVillain extends Person {

    public SuperVillain(String name, int health, int evilness) {
        super(name, health, evilness);

    }
    // made a method to return experience points

    public int getEvilnessLevel() {
        return this.experiencePoints;
    }


    @Override
    public void fight(Person opponent) {
        // generate a random number to figure out the base damage I am about to deliver to this opponent
        //generating base damage
        Random randomNumber = new Random();
        int baseDamage = randomNumber.nextInt(101); // this will give me a number between 0 and 100


        // let  take that base damage plus our experience points for the final damage
        int damage = baseDamage + this.getEvilnessLevel();

        // figure out how we want to deal that damage to the opponent
        // being fair
        if (baseDamage == 0) {
            // if the base damage was 0 then we missed
            System.out.println(this.name + " fires a sneaky blast ..... but misses!!!");
        } else {
            System.out.println(this.getName() + " hits " + opponent.getName() + " with a sneaky blast for  " + damage + " total damage ");
            // deal the damage if the base damage was not 0
            opponent.takeDamage(damage);
        }

    }


}