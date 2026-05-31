package service;

import model.Adoptator;
import model.Veterinar;
import model.Voluntar;
import repository.AdoptatorRepository;
import repository.VeterinarRepository;

import java.util.ArrayList;
import java.util.List;

public class PersoanaService {

    private AdoptatorRepository adoptatorRepository = new AdoptatorRepository();
    private VeterinarRepository veterinarRepository = new VeterinarRepository();

    private List<Voluntar> voluntari = new ArrayList<>();

    public void adaugaAdoptator(Adoptator adoptator) {
        adoptatorRepository.create(adoptator);
        System.out.println("Adoptator adaugat cu succes.");
    }

    public void afiseazaAdoptatori() {
        List<Adoptator> adoptatori = adoptatorRepository.readAll();

        if (adoptatori.isEmpty()) {
            System.out.println("Nu exista adoptatori inregistrati.");
            return;
        }

        for (Adoptator adoptator : adoptatori) {
            System.out.println(adoptator);
        }
    }

    public void actualizeazaAdoptator(Adoptator adoptator) {
        adoptatorRepository.update(adoptator);
    }

    public void stergeAdoptator(int id) {
        adoptatorRepository.delete(id);
    }

    public Adoptator gasesteAdoptatorDupaId(int id) {
        return adoptatorRepository.findById(id);
    }

    public void adaugaVeterinar(Veterinar veterinar) {
        veterinarRepository.create(veterinar);
        System.out.println("Veterinar adaugat cu succes.");
    }

    public void afiseazaVeterinari() {
        List<Veterinar> veterinari = veterinarRepository.readAll();

        if (veterinari.isEmpty()) {
            System.out.println("Nu exista veterinari inregistrati.");
            return;
        }

        for (Veterinar veterinar : veterinari) {
            System.out.println(veterinar);
        }
    }

    public void actualizeazaVeterinar(Veterinar veterinar) {
        veterinarRepository.update(veterinar);
    }

    public void stergeVeterinar(int id) {
        veterinarRepository.delete(id);
    }

    public Veterinar gasesteVeterinarDupaId(int id) {
        return veterinarRepository.findById(id);
    }

    public void adaugaVoluntar(Voluntar voluntar) {
        voluntari.add(voluntar);
        System.out.println("Voluntar adaugat cu succes.");
    }

    public void afiseazaVoluntari() {
        if (voluntari.isEmpty()) {
            System.out.println("Nu exista voluntari inregistrati.");
            return;
        }

        for (Voluntar voluntar : voluntari) {
            System.out.println(voluntar);
        }
    }
}