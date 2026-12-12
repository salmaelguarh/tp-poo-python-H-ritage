public class Client {
    private String nom;
    private String prenom;
    private String addr;
    private String num;
    private String addrElctro;
    Produit panier[];
    int n;

    public enum Genre {
        HOMME,
        FEMME
    }
    private Genre genre;

    public Client(String nom, String prenom, Genre genre, String addr,
                  String num, String addrElctro, int taillePanier) {
        this.nom = nom;
        this.prenom = prenom;
        this.genre = genre;
        this.addr = addr;
        this.num = num;
        this.addrElctro = addrElctro;
        this.panier = new Produit[taillePanier];
        this.n = 0;
    }

    // Question 8 : attention aux incohérences (null, panier plein, doublon)
    public void ajouterProduit(Produit produit) {
        if (produit == null) {
            System.out.println("Produit invalide (null).");
            return;
        }
        if (n >= panier.length) {
            System.out.println("Panier plein : impossible d'ajouter " + produit.getNom());
            return;
        }
        for (int i = 0; i < n; i++) {
            if (panier[i].getID() == produit.getID()) {
                System.out.println("Produit déjà présent dans le panier : " + produit.getNom());
                return;
            }
        }
        panier[n++] = produit;
    }

    // Question 9 : somme des prix du panier
    public double getMontantFacture() {
        double total = 0;
        for (int i = 0; i < n; i++) {
            total += panier[i].getPrix();
        }
        return total;
    }

    public String getNom() { 
        return nom; 
    }
    public void setNom(String nom) { 
        this.nom = nom; 
    }

    public String getPrenom() { 
        return prenom; 
    }
    public void setPrenom(String prenom) { 
        this.prenom = prenom; 
    }

    public Genre getGenre() { 
        return genre; 
    }
    public void setGenre(Genre genre) { 
        this.genre = genre; 
    }

    public String getAddr() { 
        return addr; 
    }
    public void setAddr(String addr) { 
        this.addr = addr; 
    }

    public String getNum() { 
        return num; 
    }
    public void setNum(String num) { 
        this.num = num; 
    }

    public String getAddrElctro() { 
        return addrElctro; 
    }
    public void setAddrElctro(String addrElctro) {
        this.addrElctro = addrElctro; 
    }

    public int getN() { 
        return n; 
    }

    @Override
    public String toString() {
        return "Client [" + prenom + " " + nom + ", " + genre + ", " + addr
                + ", " + num + ", " + addrElctro + "]";
    }
}
