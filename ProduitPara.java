public class ProduitPara extends Produit {
    private int categorie;

    public ProduitPara(String Nom, double Prix, int categorie) {
        super(Nom, Prix);
        this.categorie = categorie;
    }

    public int getCategorie() { 
        return categorie;
    }
    public void setCategorie(int categorie) {
         this.categorie = categorie; 
    }

    @Override
    public String toString() {
        return "ProduitPara [" + super.toString() + ", categorie=" + categorie + "]";
    }
}