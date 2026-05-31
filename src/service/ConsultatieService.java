package service;

import model.Consultatie;
import repository.ConsultatieRepository;
import audit.AuditService;
import java.util.List;

public class ConsultatieService {

    private ConsultatieRepository consultatieRepository = new ConsultatieRepository();

    public void adaugaConsultatie(Consultatie consultatie) {
        consultatieRepository.create(consultatie);
        AuditService.getInstance().logAction("adaugaConsultatie");
        System.out.println("Consultatie adaugata cu succes.");
    }

    public void afiseazaConsultatii() {
        List<Consultatie> consultatii = consultatieRepository.readAll();

        if (consultatii.isEmpty()) {
            System.out.println("Nu exista consultatii.");
            return;
        }

        for (Consultatie consultatie : consultatii) {
            System.out.println(consultatie);
        }
    }

    public void actualizeazaConsultatie(Consultatie consultatie) {
        consultatieRepository.update(consultatie);
    }

    public void stergeConsultatie(int id) {
        consultatieRepository.delete(id);
    }
}