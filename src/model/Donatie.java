package model;

public class Donatie {
    private int id;
    private String numeDonator;
    private double suma;
    private String dataDonatie;
    private String tipDonatie;
    private int userId;

    public Donatie() {
    }

    public Donatie(int id, String numeDonator, double suma,
                   String dataDonatie, String tipDonatie, int userId) {
        this.id = id;
        this.numeDonator = numeDonator;
        this.suma = suma;
        this.dataDonatie = dataDonatie;
        this.tipDonatie = tipDonatie;
        this.userId = userId;
    }

    public Donatie(int id, String numeDonator, double suma,
                   String dataDonatie, String tipDonatie) {
        this.id = id;
        this.numeDonator = numeDonator;
        this.suma = suma;
        this.dataDonatie = dataDonatie;
        this.tipDonatie = tipDonatie;
        this.userId = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getNumeDonator() {
        return numeDonator;
    }

    public void setNumeDonator(String numeDonator) {
        this.numeDonator = numeDonator;
    }

    public double getSuma() {
        return suma;
    }

    public void setSuma(double suma) {
        this.suma = suma;
    }

    public String getDataDonatie() {
        return dataDonatie;
    }

    public void setDataDonatie(String dataDonatie) {
        this.dataDonatie = dataDonatie;
    }

    public String getTipDonatie() {
        return tipDonatie;
    }

    public void setTipDonatie(String tipDonatie) {
        this.tipDonatie = tipDonatie;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "Donatie{" +
                "id=" + id +
                ", numeDonator='" + numeDonator + '\'' +
                ", suma=" + suma +
                ", dataDonatie='" + dataDonatie + '\'' +
                ", tipDonatie='" + tipDonatie + '\'' +
                ", userId=" + userId +
                '}';
    }
}