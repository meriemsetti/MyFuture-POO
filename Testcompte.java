public class Testcompte {
    public static void main(String[] args) {
            compte c1=new compte(123, "14/05/2026", 100);
            c1.consulter();
            c1.créditer(50);
            c1.consulter();
            c1.débiter(20);
            c1.consulter();

    }
}
