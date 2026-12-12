import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Medicament doliprane = new Medicament("Doliprane", 20.0, false, true, new Date());
        Medicament antibio   = new Medicament("Amoxicilline", 60.0, true, false, new Date());
        ProduitPara parfum   = new ProduitPara("Parfum", 200.0, 2);
        ProduitPara deo      = new ProduitPara("Déodorant", 30.0, 1);

        Client c1 = new Client("Alami", "Karim", Client.Genre.HOMME,
                "Marrakech", "0600000001", "karim@mail.com", 4);
        ClientAssure c2 = new ClientAssure("Benani", "Sara", Client.Genre.FEMME,
                "Casablanca", "0600000002", "sara@mail.com", 4, "POL123", "CNSS");
        ClientEmploye c3 = new ClientEmploye("Idrissi", "Omar", Client.Genre.HOMME,
                "Rabat", "0600000003", "omar@mail.com", 4);

        Client[] clients = { c1, c2, c3 };
        for (Client c : clients) {
            c.ajouterProduit(doliprane);
            c.ajouterProduit(antibio);
            c.ajouterProduit(parfum);
            c.ajouterProduit(deo);
            c.ajouterProduit(deo); // test d'incohérence : doublon / panier plein
        }

        for (Client c : clients) {
            System.out.println(c);
            System.out.println("Facture : " + c.getMontantFacture() + " DH\n");
        }
    }
}