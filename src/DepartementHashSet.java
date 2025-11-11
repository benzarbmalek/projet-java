import java.util.*;

public class DepartementHashSet implements IDepartement<Departement> {
    private Set<Departement> departements = new HashSet<>();

    @Override
    public void ajouterDepartement(Departement d) {
        if (departements.add(d)) {
            System.out.println("Departement ajoute ");
        } else {
            System.out.println("Departement existe ");
        }
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement() != null && d.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement d) {
        return departements.contains(d);
    }

    @Override
    public void supprimerDepartement(Departement d) {
        if (departements.remove(d)) {
            System.out.println("Departement supprimé ");
        } else {
            System.out.println("Departement non trouvé ");
        }
    }

    @Override
    public void afficherDepartements() {
        if (departements.isEmpty()) {
            System.out.println("empty");
        } else {
            for (Departement d : departements) {
                System.out.println(d);
            }
        }
    }
    @Override
    public void trierDepartementsParId() {
        Set<Departement> treeSet = new TreeSet<>(Comparator.comparingInt(Departement::getId));
        treeSet.addAll(departements);
        treeSet.forEach(System.out::println);
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        Set<Departement> treeSet = new TreeSet<>(Comparator.comparing(Departement::getNomDepartement).thenComparingInt(Departement::getNombreEmployes));
        treeSet.addAll(departements);
        treeSet.forEach(System.out::println);
    }
}
