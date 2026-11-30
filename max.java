import java.util.Scanner;

public class max {
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        int n;
        int m;
        System.out.println("donner un entier");
        n=Sc.nextInt();
        System.out.println("donner un entier");
        m=Sc.nextInt();
        if (n>m){
            System.out.println(n+"est superieur a "+m);
        }
        else{
            System.out.println(m+"est superieur a "+n);
        }
    
}
}
