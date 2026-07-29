package modele;
import java.util.Date;

public class Amprenta {
    private int id;
    private int idPersoana;
    private String tip_deget;
    private String template_hash;
    private int scor_calitate;
    private Date data_prelevare;

    public Amprenta() {}

    public Amprenta(int idPersoana, String tip_deget, String template_hash, int scor_calitate, Date data_prelevare) {
        this.idPersoana = idPersoana;
        this.tip_deget = tip_deget;
        this.template_hash = template_hash;
        this.scor_calitate = scor_calitate;
        this.data_prelevare = data_prelevare;
    }
    //punem getterii si setterii:
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public int getIdPersoana() {return idPersoana;}
    public void setIdPersoana(int idPersoana) {this.idPersoana=idPersoana;}

    public String getTip_deget() {return tip_deget;}
    public void setTip_deget(String tip_deget) {this.tip_deget=tip_deget;}

    public String getTemplate_hash() {return template_hash;}
    public void setTemplate_hash(String template_hash) {this.template_hash = template_hash;}

    public int getScor_calitate() {return scor_calitate;}
    public void setScor_calitate(int scor_calitate) {this.scor_calitate = scor_calitate;}

    public Date getData_prelevare() {return data_prelevare;}
    public void setData_prelevare(Date data_prelevare) {this.data_prelevare = data_prelevare;}
}