import java.util.Scanner;
public class tableau {
    //creer un tableau d'entier (5 entiers)
    public static void main(String[] args) {
        
    int[]T=new int[5];
    T[0]=2;
    T[1]=0;
    T[2]=1;
    T[3]=3;
    T[4]=4;
    //affichage 
    int x=0;
    T[1]=2;
    for (int i=0;i<5;i++){
        
        System.out.println(T[i]);
        x=x+1;
    }
    System.out.println("la longeur du tableau est "+x);
    int[]T1=new int[5];
    Scanner t1= new Scanner(System.in);
    for (int i=0;i<5;i++){
        T1[i]=t1.nextInt();   
     }
    for (int i=0;i<5;i++){
        System.out.println(T1[i]);
    }
    int y=0;
    for (int i=0;i<5;i++){
        y=y+T[i];
    }
    System.out.println("la somme du premier tableau est "+y);
    int[]T3=new int[5];
    for (int i=0;i<5;i++){
        T3[i]=T[i]+T1[i];
    }
    for (int i=0;i<5;i++){
    System.out.print(T3[i]);
    }
}}
