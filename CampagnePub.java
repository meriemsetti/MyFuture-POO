public class CampagnePub {

    
    String id;
    String nomClient;
    double budgetBase;
    String typeMedia;
    boolean estActive;

   
    public CampagnePub(String id, String nomClient,double budgetBase, String typeMedia) {

        this.id = id;
        this.nomClient = nomClient;
        setBudgetBase(budgetBase);
        this.typeMedia = typeMedia;
        this.estActive = true;
    }

    
    public CampagnePub(String id, String nomClient) {
        this(id, nomClient, 200.0, "Social");
    }

   
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public double getBudgetBase() {
        return budgetBase;
    }

    public void setBudgetBase(double budgetBase) {
        if (budgetBase > 0) {
            this.budgetBase = budgetBase;
        } else {
            System.out.println("Budget invalide !");
            this.budgetBase = 100.0;
        }
    }

    public String getTypeMedia() {
        return typeMedia;
    }

    public void setTypeMedia(String typeMedia) {
        this.typeMedia = typeMedia;
    }

    public boolean isEstActive() {
        return estActive;
    }

    public void setEstActive(boolean estActive) {
        this.estActive = estActive;
    }

    
    public double calculerCoutTotal() {

        double cout;

        switch (typeMedia) {*
            

            case "Social":
                cout = budgetBase * 1.15;
                break;

            case "Search":
                cout = budgetBase * 1.20;
                break;

            case "Display":
                cout = budgetBase * 1.10;
                break;

            default:
                cout = budgetBase * 1.05;
        }

        return cout;
    }

    
    public void afficher() {

        System.out.println( "ID : " + id +" Client : " + nomClient + " Media : " + typeMedia + " Budget : " + budgetBase +
            " DT  Cout total : " + calculerCoutTotal() + " DT  Active : " + estActive
        );

    }
}


    

