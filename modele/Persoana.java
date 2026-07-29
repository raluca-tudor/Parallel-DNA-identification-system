package modele;

public class Persoana {
    private int id;
    private String nume;
    private String prenume;
    private String cnp;
    private String adresa;
    private String sex;
    private String ocupatie;

    //initializam constructorul clasei gol pentru inceput:
    public Persoana() {
    }

    //Pentru a face inserarea, vom declara constructorul fara 'id' :
    public Persoana(String nume, String prenume, String cnp, String adresa, String sex, String ocupatie) {
        this.nume = nume;
        this.prenume = prenume;
        this.cnp = cnp;
        this.adresa = adresa;
        this.sex = sex;
        this.ocupatie = ocupatie;
    }

    //Acum facem getteri si setteri pt fiecare element din constructor
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getPrenume() {
        return prenume;
    }

    public void setPrenume(String prenume) {
        this.prenume = prenume;
    }

    public String getCnp() {
        return cnp;
    }

    public void setCnp(String cnp) {
        this.cnp = cnp;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getOcupatie() {
        return ocupatie;
    }

    public void setOcupatie(String ocupatie) {
        this.ocupatie = ocupatie;
    }

    @Override
    public String toString() {
        return "Persoana{" + "id=" + id + ", nume=" + nume + ", prenume=" + prenume +
                ", cnp=" + cnp + ", adresa=" + adresa + ", sex=" + sex + ", ocupatie=" + ocupatie + '}';
    }
}
