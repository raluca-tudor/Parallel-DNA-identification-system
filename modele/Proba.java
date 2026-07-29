package modele;
import java.util.Date;

public class Proba {
    private int id;
    private int idCaz;
    private String tip_proba;
    private String descriere;
    private Date data_colectare;

    public Proba() {}

    public Proba(int idCaz, String tip_proba, String descriere, Date data_colectare) {
        this.idCaz = idCaz;
        this.tip_proba = tip_proba;
        this.descriere = descriere;
        this.data_colectare = data_colectare;
    }

    //getterii si setterii pt aceasta clasa sunt:
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public int getIdCaz() {return idCaz;}
    public void setIdCaz(int idCaz) {this.idCaz=idCaz;}

    public String getTip_proba() {return tip_proba;}
    public void setTip_proba(String tip_proba) {this.tip_proba=tip_proba;}

    public String getDescriere() {return descriere;}
    public void setDescriere(String descriere) {this.descriere=descriere;}

    public Date getData_colectare() {return data_colectare;}
    public void setData_colectare(Date data_colectare) {this.data_colectare=data_colectare;}
}
