package model;

public class Consultatie {
    private int id;
    private Animal animal;
    private Veterinar veterinar;
    private String dataConsultatie;
    private String diagnostic;

    public Consultatie() {
    }

    public Consultatie(int id, Animal animal, Veterinar veterinar,
                       String dataConsultatie, String diagnostic) {
        this.id = id;
        this.animal = animal;
        this.veterinar = veterinar;
        this.dataConsultatie = dataConsultatie;
        this.diagnostic = diagnostic;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }

    public Veterinar getVeterinar() {
        return veterinar;
    }

    public void setVeterinar(Veterinar veterinar) {
        this.veterinar = veterinar;
    }

    public String getDataConsultatie() {
        return dataConsultatie;
    }

    public void setDataConsultatie(String dataConsultatie) {
        this.dataConsultatie = dataConsultatie;
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }

    @Override
    public String toString() {
        return "Consultatie{" +
                "id=" + id +
                ", animal=" + animal.getNume() +
                ", veterinar=" + veterinar.getNume() +
                ", dataConsultatie='" + dataConsultatie + '\'' +
                ", diagnostic='" + diagnostic + '\'' +
                '}';
    }
}