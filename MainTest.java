public class MainTest {

    public static void main(String[] args) {

        
        AgenceMarketing agence =
                new AgenceMarketing("Marketing Plus", 5);

        
        CampagnePub c1 =
                new CampagnePub("C101", "Orange", 1000, "Social");

        CampagnePub c2 =
                new CampagnePub("C102", "Ooredoo", 1500, "Search");

        CampagnePub c3 =
                new CampagnePub("C103", "Tunisie Telecom", 800, "Display");

        CampagnePub c4 =
                new CampagnePub("C104", "Samsung");

        
        c2.setEstActive(false);

        
        agence.ajouterCampagne(c1);
        agence.ajouterCampagne(c2);
        agence.ajouterCampagne(c3);
        agence.ajouterCampagne(c4);

        
        agence.afficherToutesLesCampagnes();

        
        System.out.println("\nRecherche de la premiere campagne inactive :");

        CampagnePub resultat = agence.rechercherPremiereInactive();

        if (resultat != null) {
            resultat.afficher();
        } else {
            System.out.println("Aucune campagne inactive !");
        }

        
        double plafond = 3000;

        int nombre = agence.compterCampagnesJusquauPlafond(plafond);

        System.out.println("\nPlafond : " + plafond + " DT");

        System.out.println("Nombre de campagnes retenues : " + nombre);

    }
}