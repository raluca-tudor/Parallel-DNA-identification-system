package modele;

public class Utilizator {
    private int id;
    private String nume;
    private String parolaHash;
    private String rol;

    public Utilizator() {}

    public Utilizator(String nume, String parolaHash, String rol) {
        this.nume=nume;
        this.parolaHash=parolaHash;
        this.rol=rol;
    }
    //getteri si setteri
    public int getId() {return id;}
    public void setId(int id) {this.id=id;}

    public String getNume() {return nume;}
    public void setNume(String nume) {this.nume=nume;}

    public String getParolaHash() {return parolaHash;}
    public void setParolaHash(String parolaHash) {this.parolaHash=parolaHash;}

    public String getRol() {return rol;}
    public void setRol(String rol) {this.rol=rol;}

}