package observer;

import model.CerereAdoptie;

public class AdoptatorNotifier implements AdoptionObserver {

    @Override
    public void update(CerereAdoptie cerere) {
        System.out.println("Notificare: Adoptatorul "
                + cerere.getAdoptator().getNume()
                + " a fost anuntat ca cererea pentru animalul "
                + cerere.getAnimal().getNume()
                + " are statusul: "
                + cerere.getStatus());
    }
}