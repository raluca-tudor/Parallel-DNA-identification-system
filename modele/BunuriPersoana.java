package modele;

public class BunuriPersoana{
    private int id;
    private int idPersoana;
    private String denumire_bun;
    private double valoare;

    public BunuriPersoana() {}

    public BunuriPersoana(int idPersoana, String denumire_bun, double valoare) {
        this.idPersoana = idPersoana;
        this.denumire_bun = denumire_bun;
        this.valoare = valoare;
    }

    //punem getteri si setteri si pt aceasta clasa:
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public int getIdPersoana() {return idPersoana;}
    public void setIdPersoana(int idPersoana) {this.idPersoana=idPersoana;}

    public String getDenumire_bun() {return denumire_bun;}
    public void setDenumire_bun(String denumire_bun) {this.denumire_bun=denumire_bun;}

    public double getValoare() {return valoare;}
    public void setValoare(double valoare) {this.valoare=valoare;}
}