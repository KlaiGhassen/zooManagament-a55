package tn.esprit.main;

import tn.esprit.entites.Animal;
import tn.esprit.entites.Zoo;

public class ZooManagement {

    public static void main(String[] args) {
        Zoo zoo = new Zoo();
        zoo.setName("belvidere");
        zoo.setCity("Ariana");
        zoo.setNbrCages(3) ;
        zoo.setAnimals(new Animal[zoo.getNbrCages()]);
        Animal lion = new Animal();
        lion.setName("simba");
        lion.setAge(18);
        lion.setMammal(true);
        zoo.addAnimal(lion);
        Animal tiger = new Animal();
        tiger.setName("bagira");
        Animal chat = new Animal();
        chat.setName("perla");
        Animal chien = new Animal();
        chien.setName("perla");
        zoo.addAnimal(tiger);
        zoo.addAnimal(chat);
        zoo.addAnimal(chien);
        System.out.println(zoo.searchAnimal(chien));
        System.out.println("zoo: " + zoo);
        zoo.deleteAnimal(tiger);
        System.out.println("zoo: " + zoo);


    }

}
