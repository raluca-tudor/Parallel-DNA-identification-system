package modele;

public class ModOperare{
    private int id;
    private int idCaz;
    private String metoda_intrare;
    private String instrumente_folosite;
    private String semnatura_specifica;

    public ModOperare() {}

    public ModOperare(int idCaz, String metoda_intrare, String instrumente_folosite, String semnatura_specifica) {
        this.idCaz = idCaz;
        this.metoda_intrare = metoda_intrare;
        this.instrumente_folosite = instrumente_folosite;
        this.semnatura_specifica = semnatura_specifica;
    }

    //getterii si setterii pt ultimul tabel de bd :3
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public int getIdCaz() {return idCaz;}
    public void setIdCaz(int idCaz) {this.idCaz=idCaz;}

    public String getMetoda_intrare() {return metoda_intrare;}
    public void setMetoda_intrare(String metoda_intrare) {this.metoda_intrare=metoda_intrare;}

    public String getInstrumente_folosite() {return instrumente_folosite;}
    public void setInstrumente_folosite(String instrumente_folosite) {this.instrumente_folosite=instrumente_folosite;}

    public String getSemnatura_specifica() {return semnatura_specifica;}
    public void setSemnatura_specifica(String semnatura_specifica) {this.semnatura_specifica=semnatura_specifica;}


}