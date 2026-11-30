import java.util.Scanner;

public class eleve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Variables
        String nom;
        String prenom;
        String matiere;
        int choix;

        
        System.out.print("Donner le nom : ");
        nom = scanner.nextLine();

        System.out.print("Donner le prenom : ");
        prenom = scanner.nextLine();

        System.out.print("Donner la matiere : ");
        matiere = scanner.nextLine();

      
        do {
            System.out.println("\n--- MENU ELEVE ---");
            System.out.println("1. Consulter les informations");
            System.out.print("Donner votre choix : ");

            choix = scanner.nextInt();

            switch (choix) {
                case 1:
                    System.out.println("\n--- INFORMATIONS DE L'ELEVE ---");
                    System.out.println("Nom : " + nom);
                    System.out.println("Prenom : " + prenom);
                    System.out.println("Matiere : " + matiere);
                    break;

                

                default:
                    System.out.println("Choix incorrect !");
            }

        } while (choix != 1);

        scanner.close();
    }
}
