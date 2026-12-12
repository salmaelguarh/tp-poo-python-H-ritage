public class ClientAssure extends Client {
    private String NumDePoliceAssur;
    private String Assureur;

    public ClientAssure(String nom, String prenom, Genre genre, String addr,
                        String num, String addrElctro, int taillePanier,
                        String NumDePoliceAssur, String Assureur) {
        super(nom, prenom, genre, addr, num, addrElctro, taillePanier);
        this.NumDePoliceAssur = NumDePoliceAssur;
        this.Assureur = Assureur;
    }

    public String getNumDePoliceAssur() { return NumDePoliceAssur; }
    public void setNumDePoliceAssur(String n) { this.NumDePoliceAssur = n; }

    public String getAssureur() { return Assureur; }
    public void setAssureur(String Assureur) { this.Assureur = Assureur; }

    @Override
    public double getMontantFacture() {
        double total = 0;
        for (int i = 0; i < n; i++) {
            Produit p = panier[i];
            if (p instanceof Medicament && ((Medicament) p).isExo()) {
                continue; // pris en charge : prix = 0
            }
            total += p.getPrix();
        }
        return total;
    }

    @Override
    public String toString() {
        return "ClientAssure [" + super.toString() + ", Police=" + NumDePoliceAssur
                + ", Assureur=" + Assureur + "]";
    }
}