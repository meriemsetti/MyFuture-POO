public class AgenceMarketing {

   
    String nomAgence;
    CampagnePub[] catalogue;
    int nbCampagnes;

    
    public AgenceMarketing(String nomAgence, int capaciteMax) {

        this.nomAgence = nomAgence;
        catalogue = new CampagnePub[capaciteMax];
        nbCampagnes = 0;
    }

    
    public boolean ajouterCampagne(CampagnePub c) {

        if (nbCampagnes < catalogue.length) {

            catalogue[nbCampagnes] = c;
            nbCampagnes++;

            return true;

        } else {

            System.out.println("Catalogue plein !");
            return false;
        }
    }

    
    public CampagnePub rechercherPremiereInactive() {

        int i = 0;

        while (i < nbCampagnes) {

            if (catalogue[i].isEstActive() == false) {
                return catalogue[i];
            }

            i++;
        }

        return null;
    }

    
    public int compterCampagnesJusquauPlafond(double plafondTotal) {

        double somme = 0;
        int compteur = 0;
        int i = 0;

        if (nbCampagnes == 0) {
            return 0;
        }

        do {

            double cout = catalogue[i].calculerCoutTotal();

            if (somme + cout <= plafondTotal) {

                somme = somme + cout;
                compteur++;
            } else {
                break;
            }

            i++;

        } while (i < nbCampagnes && somme <= plafondTotal);

        return compteur;
    }

    
    public void afficherToutesLesCampagnes() {

        System.out.println("\nAgence : " + nomAgence);
        System.out.println("Liste des campagnes :");

        for (int i = 0; i < nbCampagnes; i++) {

            catalogue[i].afficher();
        }
    }
}