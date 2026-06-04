package model;

import interfata.Afisabil;

public class Programare implements Afisabil {

    private int id;
    private Animal animal;
    private Adoptator adoptator;
    private String dataProgramare;
    private String tipProgramare;

    public Programare() {
    }

    public Programare(int id, Animal animal, Adoptator adoptator,
                      String dataProgramare, String tipProgramare) {
        this.id = id;
        this.animal = animal;
        this.adoptator = adoptator;
        this.dataProgramare = dataProgramare;
        this.tipProgramare = tipProgramare;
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

    public String getDataProgramare() {
        return dataProgramare;
    }

    public void setDataProgramare(String dataProgramare) {
        this.dataProgramare = dataProgramare;
    }

    public String getTipProgramare() {
        return tipProgramare;
    }

    public void setTipProgramare(String tipProgramare) {
        this.tipProgramare = tipProgramare;
    }

    @Override
    public void afiseazaDetalii() {
        System.out.println("===== PROGRAMARE =====");
        System.out.println("ID: " + id);
        System.out.println("Data: " + dataProgramare);
        System.out.println("Tip: " + tipProgramare);

        if (animal != null) {
            System.out.println("Animal: " + animal.getNume());
        }

        if (adoptator != null) {
            System.out.println("Adoptator: " + adoptator.getNume());
        }
    }

    @Override
    public String toString() {
        return "Programare{" +
                "id=" + id +
                ", animal=" + animal.getNume() +
                ", adoptator=" + adoptator.getNume() +
                ", dataProgramare='" + dataProgramare + '\'' +
                ", tipProgramare='" + tipProgramare + '\'' +
                '}';
    }
}