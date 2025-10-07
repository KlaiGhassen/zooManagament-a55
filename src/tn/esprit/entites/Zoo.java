package tn.esprit.entites;

import java.util.Arrays;

public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrCages;
    private int nbrAnimals;

    public Zoo() {
    }

    public Zoo(String name, String city, int nbrCages) {
        this.animals = new Animal[25];
        this.name = name;
        this.city = city;
        this.nbrCages = nbrCages;
    }

    public Animal[] getAnimals() {
        return animals;
    }

    public void setAnimals(Animal[] animals) {
        this.animals = animals;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name.isBlank()) {
            System.out.println("Name is empty");
        }
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getNbrCages() {
        return nbrCages;
    }

    public void setNbrCages(int nbrCages) {
        this.nbrCages = nbrCages;
    }

    public int getNbrAnimals() {
        return nbrAnimals;
    }

    public void setNbrAnimals(int nbrAnimals) {
        this.nbrAnimals = nbrAnimals;
    }

    void displayZoo() {
        System.out.println("Name: " + name + " city: " + this.city + " animals :" + animals + "nbr Cage: " + this.nbrCages);
    }

    @Override
    public String toString() {
        return "tn.esprit.entites.Zoo{" +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrCages=" + nbrCages +
                "animals=" + Arrays.toString(animals) +
                '}';
    }

   public boolean addAnimal(Animal animal) {
        if (searchAnimal(animal) == -1 && isZooFull()) {
            this.animals[nbrAnimals] = animal;
            this.nbrAnimals++;
            return true;
        }
        return false;
    }

    public  boolean isZooFull() {
        return nbrAnimals < nbrCages;
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < this.nbrAnimals; i++) {

            if (this.animals[i].name.equals(animal.name)) {
                return i;
            }
        }
        return -1;
    }

    public void deleteAnimal(Animal animal) {
        if (this.searchAnimal(animal) == -1) {
            int index = this.searchAnimal(animal);
            animals[index] = null;
            for (int i = index; i < this.nbrAnimals; i++) {
                if (animals[i + 1] != null) {
                    animals[i] = animals[i + 1];
                    animals[i + 1] = null;
                }
            }
            nbrAnimals--;
        }


    }

}
