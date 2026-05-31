package model;

public class Veterinar extends Persoana {
    private String specializare;
    private int aniExperienta;

    public Veterinar() {
    }

    public Veterinar(int id, String nume, String telefon, String email,
                     String specializare, int aniExperienta) {
        super(id, nume, telefon, email);
        this.specializare = specializare;
        this.aniExperienta = aniExperienta;
    }

    public String getSpecializare() {
        return specializare;
    }

    public void setSpecializare(String specializare) {
        this.specializare = specializare;
    }

    public int getAniExperienta() {
        return aniExperienta;
    }

    public void setAniExperienta(int aniExperienta) {
        this.aniExperienta = aniExperienta;
    }

    @Override
    public String toString() {
        return "Veterinar{" +
                "id=" + id +
                ", nume='" + nume + '\'' +
                ", telefon='" + telefon + '\'' +
                ", email='" + email + '\'' +
                ", specializare='" + specializare + '\'' +
                ", aniExperienta=" + aniExperienta +
                '}';
    }
}