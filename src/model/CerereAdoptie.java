package model;

public class CerereAdoptie {
    private int id;
    private Animal animal;
    private Adoptator adoptator;
    private String dataCerere;
    private String status;

    public CerereAdoptie() {
    }

    public CerereAdoptie(int id, Animal animal, Adoptator adoptator,
                         String dataCerere, String status) {
        this.id = id;
        this.animal = animal;
        this.adoptator = adoptator;
        this.dataCerere = dataCerere;
        this.status = status;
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

    public Adoptator getAdoptator() {
        return adoptator;
    }

    public void setAdoptator(Adoptator adoptator) {
        this.adoptator = adoptator;
    }

    public String getDataCerere() {
        return dataCerere;
    }

    public void setDataCerere(String dataCerere) {
        this.dataCerere = dataCerere;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "CerereAdoptie{" +
                "id=" + id +
                ", animal=" + animal.getNume() +
                ", adoptator=" + adoptator.getNume() +
                ", dataCerere='" + dataCerere + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}