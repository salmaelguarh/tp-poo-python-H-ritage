public class Produit {
    private static int compteur = 0;

    private int ID;
    private String Nom;
    private double Prix;

    public Produit(String Nom, double Prix) {
        this.ID = ++compteur;
        this.Nom = Nom;
        this.Prix = Prix;
    }

    public int getID() { 
        return ID;
     }

    public String getNom() { 
        return Nom; 
    }
    public void setNom(String Nom) {
         this.Nom = Nom; 
    }

    public double getPrix() { 
        return Prix;
     }
    public void setPrix(double Prix) { 
        this.Prix = Prix;
    }

    @Override
    public String toString() {
        return "ID=" + ID + ", Nom=" + Nom + ", Prix=" + Prix;
    }
}