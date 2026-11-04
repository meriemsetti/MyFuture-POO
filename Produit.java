import java.util.Scanner;

public class Produit {

    // definition des attributs
    String reference;
    String designation;
    double prix_HT;
    int quantité_stock;

    // constructeur de la classe produit
    public Produit(String ref, String des, double prix, int qte) {
        reference = ref;
        designation = des;
        prix_HT = prix;
        quantité_stock = qte;
    }

    public double getterprix() {
        return prix_HT;
    }

    public void setterprix(double prix) {
        if (prix > 0) {
            prix_HT = prix;
        }
    }

    public String getterref() {
        return reference;
    }

    public void setterref(String ref) {
        reference = ref;
    }

    public String getterdes() {
        return designation;
    }

    public void setterdes(String des) {
        designation = des;
    }

    public int getterqte() {
        return quantité_stock;
    }

    public void setterqte(int qte) {
        if (qte > 0) {
            quantité_stock = qte;
        }
    }

    public double calculvaleurstock() {
        return prix_HT * quantité_stock;
    }

    void appliquerRemise(double pourcentage) {
        prix_HT = prix_HT - (prix_HT * pourcentage) / 100;
    }

    void afficher() {
        System.out.println("La reference du produit = " + reference);
        System.out.println("La designation du produit = " + designation);
        System.out.println("La quantité du stock = " + quantité_stock);
        System.out.println("Le prix du produit = " + prix_HT);
    }

    // main
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Produit p = new Produit("P001", "PC", 1500, 10);

        int choix;

        do {
            System.out.println("\n***** MENU *****");
            System.out.println("1- Afficher les details du produit");
            System.out.println("2- Calculer la valeur du stock");
            System.out.println("3- Appliquer une remise");
            System.out.println("4- Quitter");

            System.out.println("Donner votre choix :");
            choix = sc.nextInt();

            switch (choix) {

                case 1:
                    p.afficher();
                    break;

                case 2:
                    System.out.println("La valeur du stock = " + p.calculvaleurstock());
                    break;

                case 3:
                    System.out.println("Donner le pourcentage de remise :");
                    double remise = sc.nextDouble();
                    p.appliquerRemise(remise);
                    System.out.println("Le nouveau prix = " + p.getterprix());
                    break;

                case 4:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 4);

        sc.close();
    }
}


