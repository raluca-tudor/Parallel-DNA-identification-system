package modele;
import java.util.Date;

public class ProfilADN {
    private int id;
    private int idPersoana;
    private double D3S1358_a1;
    private double D3S1358_a2;
    private double vWA_a1;
    private double vWA_a2;
    private double FGA_a1;
    private double FGA_a2;
    private double D8S1179_a1;
    private double D8S1179_a2;
    private String sursaProba;
    private Date dataPrelevarii;

    //initializam la inceput constructorul clasei, vid
    public ProfilADN() {}

    //Constructorul pentru valori aleatorii
    public ProfilADN(int idPersoana, double D3S1358_a1, double D3S1358_a2, double vWA_a1, double vWA_a2, double FGA_a1, double FGA_a2, double D8S1179_a1, double D8S1179_a2, String sursaProba, Date dataPrelevarii) {
        this.idPersoana = idPersoana;
        this.D3S1358_a1 = D3S1358_a1;
        this.D3S1358_a2 = D3S1358_a2;
        this.vWA_a1 = vWA_a1;
        this.vWA_a2 = vWA_a2;
        this.FGA_a1 = FGA_a1;
        this.FGA_a2 = FGA_a2;
        this.D8S1179_a1 = D8S1179_a1;
        this.D8S1179_a2 = D8S1179_a2;
        this.sursaProba = sursaProba;
        this.dataPrelevarii = dataPrelevarii;
    }

    //Getteri si setteri pentru toate elementele din clasa ProfilADN:
    public int getId() {return id;}
    public void setId(int id) {this.id=id;}

    public int getIdPersoana() {return idPersoana;}
    public void setIdPersoana(int idPersoana) {this.idPersoana=idPersoana;}

    public double getD3S1358_a1() {return D3S1358_a1;}
    public void setD3S1358_a1(double D3S1358_a1) {this.D3S1358_a1=D3S1358_a1;}

    public double getD3S1358_a2() {return D3S1358_a2;}
    public void setD3S1358_a2(double D3S1358_a2) {this.D3S1358_a2=D3S1358_a2;}

    public double getvWA_a1() {return vWA_a1;}
    public void setvWa_a1(double vWA_a1) {this.vWA_a1=vWA_a1;}

    public double getvWA_a2() {return vWA_a2;}
    public void setvWa_a2(double vWA_a2) {this.vWA_a2=vWA_a2;}

    public double getFGA_a1() {return FGA_a1;}
    public void setFGA_a1(double FGA_a1) {this.FGA_a1=FGA_a1;}

    public double getFGA_a2() {return FGA_a2;}
    public void setFGA_a2(double FGA_a2) {this.FGA_a2=FGA_a2;}

    public double getD8S1179_a1() {return D8S1179_a1;}
    public void setD8S1179_a1(double D8S1179_a1) {this.D8S1179_a1=D8S1179_a1;}

    public double getD8S1179_a2() {return D8S1179_a2;}
    public void setD8S1179_a2(double D8S1179_a2) {this.D8S1179_a2=D8S1179_a2;}

    public String getSursaProba() {return sursaProba;}
    public void setSursaProba(String sursaProba) {this.sursaProba = sursaProba;}

    public Date getDataPrelevarii() {return dataPrelevarii;}
    public void setDataPrelevarii(Date dataPrelevarii) {this.dataPrelevarii = dataPrelevarii;}

}