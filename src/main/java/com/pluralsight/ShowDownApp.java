package com.pluralsight;

public class ShowDownApp {
    public static void main(String[] args) {

        Person somePerson = new Person("eric", 500, 100);
        SuperHero someSuperHero = new SuperHero("Super Eric", 150, 50);
        superVillain someVillain = new superVillain("Evil Lovi", 500,  65 );



        System.out.println("The person has this much experience:" + somePerson.getExperiencePoints());
        // gave it its own method
        System.out.println("The hero has this much power:" + someSuperHero.getPowerLevel());
        System.out.println("The villan has this much evilness " + someVillain);

        //print out some info about each Person
        System.out.println(somePerson.getStatus());
        System.out.println(someSuperHero.getStatus());
        System.out.println(someVillain.getStatus());

        // made an if statement to print out if person is alive or dead
        if(somePerson.isAlive()){
            System.out.println(somePerson.getName() + " is alive");
        }else{
            System.out.println(somePerson.getName() + " is dead");
        }

          // if statement of  superhero lives or has perished lol
        if(someSuperHero.isAlive()){
            System.out.println(someSuperHero.getName() + " lives");
        }else{
            System.out.println(someSuperHero.getName() + " has perished");
        }
     // fights made
        someSuperHero.fight(someVillain);
        someVillain.fight(somePerson);
        someVillain.fight(someSuperHero);


        System.out.println(somePerson.getStatus());
        System.out.println(someSuperHero.getStatus());
        System.out.println(someVillain.getStatus());
    }



}
