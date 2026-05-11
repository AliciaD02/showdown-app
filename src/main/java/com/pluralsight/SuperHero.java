package com.pluralsight;

public class SuperHero extends Person {
    //


    public SuperHero(String name, int health, int powerLevel) {
        // when we create a superhero
        // the parent class already knows how to deal with
        // name,health, and experiencePoints
        super(name, health, powerLevel); // as in experiencePoints ( you can choose what to call it but its the same)
        // so we use super to call the parent constructor

    }
    public int getPowerLevel() {

        return this.experiencePoints;
    }
}
