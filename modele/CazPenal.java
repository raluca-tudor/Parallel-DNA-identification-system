package modele;
import java.util.Date;

public class CazPenal{
    private int id;
    private String tip_infractiune;
    private String gravitate;
    private String locatie;
    private Date data_fapta;
    private String status_caz;

    public CazPenal() {}

    public CazPenal(String tip_infractiune, String gravitate, String locatie, Date data_fapta, String status_caz){
        this.tip_infractiune = tip_infractiune;
        this.gravitate = gravitate;
        this.locatie = locatie;
        this.data_fapta = data_fapta;
        this.status_caz = status_caz;
    }

    //nu uitam de getteri si setteri :))
    public int getId() {return id;}
    public void setId(int id) {this.id=id;}

    public String getTip_infractiune() {return tip_infractiune;}
    public void setTip_infractiune(String tip_infractiune) {this.tip_infractiune=tip_infractiune;}

    public String getGravitate() {return gravitate;}
    public void setGravitate(String gravitate) {this.gravitate=gravitate;}

    public String getLocatie() {return locatie;}
    public void setLocatie(String locatie) {this.locatie=locatie;}

    public Date getData_fapta() {return data_fapta;}
    public void setData_fapta(Date data_fapta) {this.data_fapta=data_fapta;}

    public String getStatus_caz() {return status_caz;}
    public void setStatus_caz(String status_caz) {this.status_caz=status_caz;}

}