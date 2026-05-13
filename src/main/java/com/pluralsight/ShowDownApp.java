package com.pluralsight;

import java.util.ArrayList;

public class ShowDownApp {
    public static void main(String[] args) {

        //create a list to hold our people
        ArrayList<Person> myPeople = new ArrayList<>();


        Person somePerson = new Person("eric", 500, 100);
        SuperHero someSuperHero = new SuperHero("Super Eric", 150, 50);
        SuperVillain someVillain = new SuperVillain("Evil Lovi", 500, 65);

        // dif people
        myPeople.add(someVillain);
        //  myPeople.add(somePerson);
        myPeople.add(someSuperHero);

        for (Person person : myPeople) {

            if (person instanceof SuperHero) {
                SuperHero theHero = (SuperHero) person;
                System.out.println("this was a super hero " + theHero.getPowerLevel());

            }
            if (person instanceof SuperVillain) {

                SuperVillain theVillain = (SuperVillain) person;
                System.out.println("this was a Villain " + theVillain.getEvilnessLevel());
            }
        }

        System.out.println("The person has this much experience:" + somePerson.getExperiencePoints());
        // gave it its own method
        System.out.println("The hero has this much power:" + someSuperHero.getPowerLevel());
        System.out.println("The villain has this much evilness " + someVillain);

        //print out some info about each Person
        System.out.println(somePerson.getStatus());
        System.out.println(someSuperHero.getStatus());
        System.out.println(someVillain.getStatus());


            // made an if statement to print out if person is alive or dead
            if (somePerson.isAlive()) {
                System.out.println(somePerson.getName() + " is alive");
            } else {
                System.out.println(somePerson.getName() + " is dead");
            }

            // if statement of  superhero lives or has perished lol
            if (someSuperHero.isAlive()) {
                System.out.println(someSuperHero.getName() + " lives");
            } else {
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
