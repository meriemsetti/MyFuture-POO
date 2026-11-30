import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Saisie 
        Etudiant e = new Etudiant("", "", "", 0, "");
        e.saisir(sc);

        // Affichage
        System.out.println("\n===== ETUDIANT =====");
        e.afficher();

        //  Tableau de 3 notes reelles
        double[] notes = new double[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Donner la note " + (i + 1) + " : ");
            notes[i] = sc.nextDouble();
        }

        // Afficher 
        System.out.println("LES NOTES ");

        for (int i = 0; i < 3; i++) {
            System.out.println(notes[i]);
        }

        //  Chercher la plus grande et la plus petite note
        double max = notes[0];
        double min = notes[0];

        for (int i = 1; i < 3; i++) {

            if (notes[i] > max) {
                max = notes[i];
            }

            if (notes[i] < min) {
                min = notes[i];
            }
        }

        System.out.println("La plus grande note est : " + max);
        System.out.println("La plus petite note est : " + min);

        sc.close();
    }
}