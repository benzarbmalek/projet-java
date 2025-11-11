public class Main {
    public static void main(String[] args) {

        DepartementHashSet service = new DepartementHashSet();

        Departement d1 = new Departement(1, "unix", 11);
        Departement d2 = new Departement(2, "java", 10);
        Departement d3 = new Departement(3, "analyse", 15);
        Departement d4 = new Departement(4, "anglais", 9);
        Departement d5 = new Departement(1, "tla", 8);

        service.ajouterDepartement(d1);
        service.ajouterDepartement(d2);
        service.ajouterDepartement(d3);
        service.ajouterDepartement(d4);
        service.ajouterDepartement(d5);

        service.afficherDepartements();

        System.out.println(service.rechercherDepartement("java"));
        System.out.println(service.rechercherDepartement("bd"));
        System.out.println(service.rechercherDepartement(d2));

        service.supprimerDepartement(d3);
        service.supprimerDepartement(new Departement(99, "bd", 0));

        service.afficherDepartements();

        service.trierDepartementsParId();
        service.trierDepartementsParNomEtNombreEmployes();
    }
}
