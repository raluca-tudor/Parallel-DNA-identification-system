package modele;

public class CorelareProba{
    private int id;
    private int idProba;
    private int idADN;
    private int scor_potrivire;
    private String metoda_potrivire;
    private String status_corelare;

    public CorelareProba() {}

    public CorelareProba(int idProba, int idADN, int scor_potrivire, String metoda_potrivire, String status_corelare) {
        this.idProba = idProba;
        this.idADN = idADN;
        this.scor_potrivire = scor_potrivire;
        this.metoda_potrivire = metoda_potrivire;
        this.status_corelare = status_corelare;
    }

    //again, getteri si setteri :))
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public int getIdProba() {return idProba;}
    public void setIdProba(int idProba) {this.idProba=idProba;}

    public int getIdADN() {return idADN;}
    public void setIdADN(int idADN) {this.idADN=idADN;}

    public int getScor_potrivire() {return scor_potrivire;}
    public void setScor_potrivire(int scor_potrivire) {this.scor_potrivire=scor_potrivire;}

    public String getMetoda_potrivire() {return metoda_potrivire;}
    public void setMetoda_potrivire(String metoda_potrivire) {this.metoda_potrivire=metoda_potrivire;}

    public String getStatus_corelare() {return status_corelare;}
    public void setStatus_corelare(String status_corelare) {this.status_corelare=status_corelare;}

}