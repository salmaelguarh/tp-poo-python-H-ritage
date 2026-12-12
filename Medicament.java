import java.util.Date;

public class Medicament extends Produit {
    private boolean Prescrit;
    private boolean Exo;
    private Date DataExp;

    public Medicament(String Nom, double Prix, boolean Prescrit, boolean Exo, Date DataExp) {
        super(Nom, Prix);
        this.Prescrit = Prescrit;
        this.Exo = Exo;
        this.DataExp = DataExp;
    }

    public boolean isPrescrit() { 
        return Prescrit; 
    }
    public void setPrescrit(boolean Prescrit) { 
        this.Prescrit = Prescrit; 
    }

    public boolean isExo() { 
        return Exo; 
    }
    public void setExo(boolean Exo) { 
        this.Exo = Exo; 
    }

    public Date getDataExp() { 
        return DataExp; 
    }
    public void setDataExp(Date DataExp) { 
        this.DataExp = DataExp; 
    }

    @Override
    public String toString() {
        return "Medicament [" + super.toString() + ", Prescrit=" + Prescrit
                + ", Exo=" + Exo + ", DataExp=" + DataExp + "]";
    }
}