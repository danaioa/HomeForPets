package model;

public class Adoptator extends Persoana {
    private String adresa;
    private boolean experientaCuAnimale;
    private int varsta;
    private String ocupatie;
    private String cnp;
    private String timpLiber;

    public Adoptator() {
    }

    public Adoptator(int id, String nume, String telefon, String email,
                     String adresa, boolean experientaCuAnimale) {
        super(id, nume, telefon, email);
        this.adresa = adresa;
        this.experientaCuAnimale = experientaCuAnimale;
    }

    public Adoptator(int id, String nume, String telefon, String email,
                     String adresa, boolean experientaCuAnimale,
                     int varsta, String ocupatie, String cnp, String timpLiber) {
        super(id, nume, telefon, email);
        this.adresa = adresa;
        this.experientaCuAnimale = experientaCuAnimale;
        this.varsta = varsta;
        this.ocupatie = ocupatie;
        this.cnp = cnp;
        this.timpLiber = timpLiber;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public boolean isExperientaCuAnimale() {
        return experientaCuAnimale;
    }

    public void setExperientaCuAnimale(boolean experientaCuAnimale) {
        this.experientaCuAnimale = experientaCuAnimale;
    }

    public int getVarsta() {
        return varsta;
    }

    public void setVarsta(int varsta) {
        this.varsta = varsta;
    }

    public String getOcupatie() {
        return ocupatie;
    }

    public void setOcupatie(String ocupatie) {
        this.ocupatie = ocupatie;
    }

    public String getCnp() {
        return cnp;
    }

    public void setCnp(String cnp) {
        this.cnp = cnp;
    }

    public String getTimpLiber() {
        return timpLiber;
    }

    public void setTimpLiber(String timpLiber) {
        this.timpLiber = timpLiber;
    }

    @Override
    public String toString() {
        return "Adoptator{" +
                "id=" + id +
                ", nume='" + nume + '\'' +
                ", telefon='" + telefon + '\'' +
                ", email='" + email + '\'' +
                ", adresa='" + adresa + '\'' +
                ", experientaCuAnimale=" + experientaCuAnimale +
                ", varsta=" + varsta +
                ", ocupatie='" + ocupatie + '\'' +
                ", cnp='" + cnp + '\'' +
                ", timpLiber='" + timpLiber + '\'' +
                '}';
    }
}