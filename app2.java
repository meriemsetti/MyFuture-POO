import java.util.Scanner;

public class app2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("donner un entier a");
        a=sc.nextInt();
        int b;
        System.out.println("donner un entier b");
        b=sc.nextInt();
        if (a>b){
            System.out.println("le nombre " +a+" est superieur a "+b);
        }
        else {
            System.out.println("le nombre " +b+" est superieur a "+a);
        }

    }
    
}
