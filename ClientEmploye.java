public class ClientEmploye extends Client {

    public ClientEmploye(String nom, String prenom, Genre genre, String addr,
                         String num, String addrElctro, int taillePanier) {
        super(nom, prenom, genre, addr, num, addrElctro, taillePanier);
    }

    @Override
    public double getMontantFacture() {
        double total = 0;
        for (int i = 0; i < n; i++) {
            Produit p = panier[i];
            if (p instanceof ProduitPara) {
                total += p.getPrix() * 0.85;   // remise de 15 %
            } else if (p instanceof Medicament) {
                total += p.getPrix() * 0.95;   // remise de 5 %
            } else {
                total += p.getPrix();
            }
        }
        return total;
    }

    @Override
    public String toString() {
        return "ClientEmploye [" + super.toString() + "]";
    }
}