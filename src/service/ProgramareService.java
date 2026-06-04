package service;

import model.Programare;
import repository.ProgramareRepository;

import java.util.List;

public class ProgramareService {

    private ProgramareRepository programareRepository = new ProgramareRepository();

    public void adaugaProgramare(Programare programare) {
        programareRepository.create(programare);
        System.out.println("Programare adaugata cu succes.");
    }

    public void afiseazaProgramari() {
        List<Programare> programari = programareRepository.readAll();

        if (programari.isEmpty()) {
            System.out.println("Nu exista programari.");
            return;
        }

        for (Programare programare : programari) {
            System.out.println(programare);
        }
    }

    public List<Programare> getProgramariAdoptator(int adoptatorId) {
        return programareRepository.readByAdoptatorId(adoptatorId);
    }

    public void actualizeazaProgramare(Programare programare) {
        programareRepository.update(programare);
    }

    public void stergeProgramare(int id) {
        programareRepository.delete(id);
    }

    public boolean existaProgramare(int animalId, String data, String tip) {
        return programareRepository.existaProgramare(animalId, data, tip);
    }
}