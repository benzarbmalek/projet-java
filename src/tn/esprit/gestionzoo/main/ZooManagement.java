package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;

public class ZooManagement {
    int nbrCages;
    String zooName;

    public static void main(String[] args) {

        Animal lion = new Animal("lion", "Lion blanc", 5, true);
        Animal elephant = new Animal("elephant", "elephant", 7, true);
        Animal monkey = new Animal("monkey", "9rayed", 2, true);
        Animal zarafa = new Animal("zarafa", "zizi", 4, true);



        Zoo myZoo = new Zoo("Zoo", "Tunis");
        Zoo kids = new Zoo( "ZK", "Sousse");
        myZoo.displayZoo();
        kids.displayZoo();
        // System.out.println(myZoo.toString());
        System.out.println(lion);
        System.out.println(elephant);
        myZoo.addAnimal(lion);
        myZoo.addAnimal(elephant);
        myZoo.addAnimal(monkey);
        kids.addAnimal(zarafa);
        myZoo.displayAnimals();
        myZoo.removeAnimal(elephant);

        System.out.println("Le zoo est plein ? " + myZoo.isZooFull());

        // test 1
        int result1 = myZoo.searchAnimal(lion);
        if (result1 != -1) {
            System.out.println("Animal trouvé : " + myZoo.getAnimals()[result1]);
        }
        /* test 2
        Animal lion2 = new Animal("lion", "Lion blanc", 5, true);
        int result2 = myZoo.searchAnimal(lion2);
        if (result2 != -1) {
            System.out.println("Animal trouvé: " + myZoo.animals[result2]);
        }*/
        System.out.println("Le zoo avec le plus d'animaux est" + Zoo.comparerZoo(myZoo, kids) );



    }
}


