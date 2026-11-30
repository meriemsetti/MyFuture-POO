public class compte {
    int numerodecompte;
    String dateouv;
    double mtinitiale;

    public compte(int a, String b,double c){
        numerodecompte=a;
        dateouv=b;
        mtinitiale=c;

    }
    public void créditer(double m ){
        mtinitiale= mtinitiale+m;

    }
    public void débiter (double n){
        mtinitiale=mtinitiale-n;

    }
    public void consulter (){
        System.out.println("le numero de compte= "+numerodecompte);
        System.out.println("la date d'ouverture est "+dateouv );
        System.out.println("le montant ="+mtinitiale);

    }
    

}



    



