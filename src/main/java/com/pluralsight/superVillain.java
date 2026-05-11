package com.pluralsight;

  //public class superVillain {

 // in order to add a child you need to extend the family
    public class superVillain extends Person {

        public superVillain(String name, int health, int evilness) {
            super(name,health,evilness);

        }
        public int getEvilnessLevel() {
            return this.experiencePoints;
        }
    }

