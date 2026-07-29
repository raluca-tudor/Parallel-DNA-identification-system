package modele;
import java.util.Date;

public class Cazier {
    private int id;
    private int idPersoana;
    private int idCaz;
    private String pedeapsa;
    private Date data_condamnare;

    public Cazier() {}

    public Cazier(int idPersoana, int idCaz, String pedeapsa, Date data_condamnarii) {
        this.idPersoana = idPersoana;
        this.idCaz = idCaz;
        this.pedeapsa = pedeapsa;
        this.data_condamnare = data_condamnare;
    }

    //acum punem getteri si setteri:
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public int getIdPersoana() {return idPersoana;}
    public void setIdPersoana(int idPersoana) {this.idPersoana=idPersoana;}

    public int getIdCaz() {return idCaz;}
    public void setIdCaz(int idCaz) {this.idCaz = idCaz;}

    public String getPedeapsa() {return pedeapsa;}
    public void setPedeapsa(String pedeapsa) {this.pedeapsa=pedeapsa;}

    public Date getData_condamnare() {return data_condamnare;}
    public void setData_condamnare(Date data_condamnare) {this.data_condamnare=data_condamnare;}
}