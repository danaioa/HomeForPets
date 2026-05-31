package service;

import exception.AnimalIndisponibilException;
import exception.EntitateNegasitaException;
import model.CerereAdoptie;

import java.util.HashMap;
import java.util.Map;

import observer.AdoptionNotificationService;
import observer.AdoptatorNotifier;

public class AdoptieService {

    private Map<Integer, CerereAdoptie> cereriAdoptie = new HashMap<>();
    private AdoptionNotificationService notificationService = new AdoptionNotificationService();

    public AdoptieService() {
        notificationService.addObserver(new AdoptatorNotifier());
    }

    public void creeazaCerere(CerereAdoptie cerere) throws AnimalIndisponibilException {
        if (!cerere.getAnimal().isDisponibilPentruAdoptie()) {
            throw new AnimalIndisponibilException();
        }

        cereriAdoptie.put(cerere.getId(), cerere);

        System.out.println("NOTIFICARE ADMIN: Cerere noua de adoptie pentru animalul "
                + cerere.getAnimal().getNume()
                + " de la adoptatorul "
                + cerere.getAdoptator().getNume());

        System.out.println("Cerere de adoptie creata cu succes.");
    }

    public void aprobaCerere(int idCerere) throws EntitateNegasitaException {
        CerereAdoptie cerere = cereriAdoptie.get(idCerere);

        if (cerere == null) {
            throw new EntitateNegasitaException();
        }

        cerere.setStatus("APROBATA");
        cerere.getAnimal().setDisponibilPentruAdoptie(false);
        notificationService.notifyObservers(cerere);

        System.out.println("Cererea a fost aprobata.");
    }

    public void respingeCerere(int idCerere) throws EntitateNegasitaException {
        CerereAdoptie cerere = cereriAdoptie.get(idCerere);

        if (cerere == null) {
            throw new EntitateNegasitaException();
        }

        cerere.setStatus("RESPINSA");
        notificationService.notifyObservers(cerere);

        System.out.println("Cererea a fost respinsa.");
    }

    public void afiseazaCereri() {
        if (cereriAdoptie.isEmpty()) {
            System.out.println("Nu exista cereri de adoptie.");
            return;
        }

        for (CerereAdoptie cerere : cereriAdoptie.values()) {
            System.out.println(cerere);
        }
    }

    public CerereAdoptie gasesteCerereDupaId(int id) {
        return cereriAdoptie.get(id);
    }
}