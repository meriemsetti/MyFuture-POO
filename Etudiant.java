import java.util.Scanner;

public class Etudiant {

    //  Les attributs
    String codeE;
    String nom;
    String prenom;
    int age;
    String ville;

    //  Constructeur parametre
    public Etudiant(String codeE, String nom, String prenom, int age, String ville) {
        this.codeE = codeE;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.ville = ville;
    }

    //  Getter et Setter 
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    //  Procedure saisir
    public void saisir(Scanner sc) {

        System.out.print("Donner le code : ");
        codeE = sc.nextLine();

        System.out.print("Donner le nom : ");
        nom = sc.nextLine();

        System.out.print("Donner le prenom : ");
        prenom = sc.nextLine();

        System.out.print("Donner l'age : ");
        age = sc.nextInt();
        sc.nextLine();

        System.out.print("Donner la ville : ");
        ville = sc.nextLine();
    }

    //  Procedure afficher
    public void afficher() {

        System.out.println("Code : " + codeE);
        System.out.println("Nom : " + nom);
        System.out.println("Prenom : " + prenom);
        System.out.println("Age : " + age);
        System.out.println("Ville : " + ville);
    }
}