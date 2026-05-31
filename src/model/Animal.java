package model;

public class Animal {
    private int id;
    private String nume;
    private String specie;
    private String rasa;
    private int varsta;
    private String sex;
    private boolean disponibilPentruAdoptie;
    private String stareSanatate;

    public Animal() {
    }

    public Animal(int id, String nume, String specie, String rasa, int varsta, String sex,
                  boolean disponibilPentruAdoptie, String stareSanatate) {
        this.id = id;
        this.nume = nume;
        this.specie = specie;
        this.rasa = rasa;
        this.varsta = varsta;
        this.sex = sex;
        this.disponibilPentruAdoptie = disponibilPentruAdoptie;
        this.stareSanatate = stareSanatate;
    }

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

    public String getSpecie() {
        return specie;
    }

    public void setSpecie(String specie) {
        this.specie = specie;
    }

    public String getRasa() {
        return rasa;
    }

    public void setRasa(String rasa) {
        this.rasa = rasa;
    }

    public int getVarsta() {
        return varsta;
    }

    public void setVarsta(int varsta) {
        this.varsta = varsta;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public boolean isDisponibilPentruAdoptie() {
        return disponibilPentruAdoptie;
    }

    public void setDisponibilPentruAdoptie(boolean disponibilPentruAdoptie) {
        this.disponibilPentruAdoptie = disponibilPentruAdoptie;
    }

    public String getStareSanatate() {
        return stareSanatate;
    }

    public void setStareSanatate(String stareSanatate) {
        this.stareSanatate = stareSanatate;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "id=" + id +
                ", nume='" + nume + '\'' +
                ", specie='" + specie + '\'' +
                ", rasa='" + rasa + '\'' +
                ", varsta=" + varsta +
                ", sex='" + sex + '\'' +
                ", disponibilPentruAdoptie=" + disponibilPentruAdoptie +
                ", stareSanatate='" + stareSanatate + '\'' +
                '}';
    }
}