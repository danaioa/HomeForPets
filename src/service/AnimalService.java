package service;
import audit.AuditService;
import model.Animal;
import repository.AnimalRepository;

import java.util.List;
import java.util.TreeSet;

public class AnimalService {

    private AnimalRepository animalRepository = new AnimalRepository();
    private TreeSet<String> numeAnimaleSortate = new TreeSet<>();

    public void adaugaAnimal(Animal animal) {
        animalRepository.create(animal);
        numeAnimaleSortate.add(animal.getNume());
        AuditService.getInstance().logAction("adaugaAnimal");
        System.out.println("Animal adaugat cu succes.");
    }

    public void afiseazaToateAnimalele() {
        List<Animal> animale = animalRepository.readAll();

        if (animale.isEmpty()) {
            System.out.println("Nu exista animale in sistem.");
            return;
        }

        for (Animal animal : animale) {
            System.out.println(animal);
        }
    }

    public void afiseazaAnimaleDisponibile() {
        List<Animal> animale = animalRepository.readAll();
        boolean gasit = false;

        for (Animal animal : animale) {
            if (animal.isDisponibilPentruAdoptie()) {
                System.out.println(animal);
                gasit = true;
                AuditService.getInstance().logAction("afiseazaAnimal");

            }
        }

        if (!gasit) {
            System.out.println("Nu exista animale disponibile pentru adoptie.");
        }
    }

    public void cautaDupaSpecie(String specie) {
        List<Animal> animale = animalRepository.readAll();
        boolean gasit = false;

        for (Animal animal : animale) {
            if (animal.getSpecie().equalsIgnoreCase(specie)) {
                System.out.println(animal);
                gasit = true;
            }
        }

        if (!gasit) {
            System.out.println("Nu exista animale din specia cautata.");
        }
    }

    public void cautaDupaVarsta(int varsta) {
        List<Animal> animale = animalRepository.readAll();
        boolean gasit = false;

        for (Animal animal : animale) {
            if (animal.getVarsta() == varsta) {
                System.out.println(animal);
                gasit = true;
            }
        }

        if (!gasit) {
            System.out.println("Nu exista animale cu aceasta varsta.");
        }
    }

    public void actualizeazaAnimal(Animal animal) {
        animalRepository.update(animal);
    }

    public void stergeAnimal(int id) {
        animalRepository.delete(id);
        AuditService.getInstance().logAction("stergeAnimal");
    }

    public void afiseazaNumeAnimaleSortate() {
        List<Animal> animale = animalRepository.readAll();

        numeAnimaleSortate.clear();

        for (Animal animal : animale) {
            numeAnimaleSortate.add(animal.getNume());
        }

        if (numeAnimaleSortate.isEmpty()) {
            System.out.println("Nu exista nume de animale inregistrate.");
            return;
        }

        for (String nume : numeAnimaleSortate) {
            System.out.println(nume);
        }
    }

    public Animal gasesteAnimalDupaId(int id) {
        return animalRepository.findById(id);
    }

    public List<Animal> getAnimale() {
        return animalRepository.readAll();
    }
}
