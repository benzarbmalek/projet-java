public class Main {
    public static void main(String[] args) {
        AffectationHashMap gestion = new AffectationHashMap();

        Employe e1 = new Employe(103, "bz", "malek");
        Employe e2 = new Employe(101, "glz", "nour");
        Employe e3 = new Employe(105, "by", "mhmd");
        Departement d1 = new Departement("RH", "Rsrc humaine");
        Departement d2 = new Departement("IT", "info");
        Departement d3 = new Departement("FIN", "finance");

        gestion.ajouterEmployeDepartement(e1, d1);
        gestion.ajouterEmployeDepartement(e2, d2);
        gestion.ajouterEmployeDepartement(e3, d3);
        gestion.afficherEmployesEtDepartements();
        gestion.ajouterEmployeDepartement(e1, d2);
        gestion.afficherEmployes();
        gestion.afficherDepartements();
        gestion.rechercherEmploye(e2);
        gestion.rechercherDepartement(d1);
        gestion.trierMap();
        gestion.supprimerEmployeEtDepartement(e2, d2);
        gestion.supprimerEmploye(e3);
        gestion.afficherEmployesEtDepartements();
    }
}