package tn.esprit.gestionzoo.entities;


public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    private int nbrCages = 25 ;
    private int i ;

    public Zoo(String name, String city) {
        animals = new Animal[nbrCages];
        this.setName (name);
        this.city = city;
    }

    public Animal[] getAnimals() {
        return animals;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public int getNbrCages() {
        return nbrCages;
    }

    public int getI() {
        return i;
    }

    public void setAnimals(Animal[] animals) {
        this.animals = animals;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println(" nom du zoo ne peut pas etre vide" );
        }
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setNbrCages(int nbrCages) {
        this.nbrCages = nbrCages;
    }

    public void setI(int i) {
        this.i = i;
    }

    public boolean isZooFull() {
        return i >= nbrCages;
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.i > z2.i) {
            return z1;
        } else {
            return z2;
        }
    }

    public void displayZoo() {
        System.out.println("Nom du zoo: " + this.name);
        System.out.println("Ville: " + this.city);
        System.out.println("Nbr de cages: " + this.nbrCages);
        System.out.println("Capacité animaux: " + this.animals.length);
    }
    public String toString() {
        return "Zoo: " + name + " - " + city + " (" + i + "/" + nbrCages + " animaux)";
    }

    public boolean addAnimal(Animal animal) {
        if (i >= nbrCages) {
            System.out.println(" Zoo plein !");
            return false;
        }
        if (searchAnimal(animal) != -1) {
            System.out.println("Animal déjà présent !");
            return false;
        }
        if (i < animals.length) {
                animals[i] = animal;
                i++;
                return true;
            } else {
                return false;
            }
    }
    public void displayAnimals() {
        if (i == 0) {
            System.out.println("Le zoo ne contient aucun animal");
            return;
        }
        for (int j = 0; j < i; j++) {
            System.out.println((j + 1) + ". " + animals[j].toString());
        }
        System.out.println("Total: " + i + " animal(s)");
    }

    public int searchAnimal(Animal animal) {
        for (int j = 0; j < i; j++) {
            if (animals[j].getName().equals(animal.getName())) {
                System.out.println(" Animal trouvé à l'indice " + j + " : " + animals[j].getName());
                return j;
            }
        }
        return -1;
    }

    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) {
            System.out.println(" Animal non trouve dans le zoo");
            return false;
        }

        for (int j = index; j < i - 1; j++) {
            animals[j] = animals[j + 1];
        }
        animals[i - 1] = null;
        i--;
        System.out.println(" Animal supprime avec succès !");
        return true;
    }
}


