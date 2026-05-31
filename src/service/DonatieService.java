package service;

import model.Donatie;
import repository.DonatieRepository;

import java.util.List;

public class DonatieService {

    private DonatieRepository donatieRepository = new DonatieRepository();

    public void adaugaDonatie(Donatie donatie) {
        donatieRepository.create(donatie);
        System.out.println("Donatie inregistrata cu succes.");
    }

    public void afiseazaDonatii() {
        List<Donatie> donatii = donatieRepository.readAll();

        if (donatii.isEmpty()) {
            System.out.println("Nu exista donatii.");
            return;
        }

        for (Donatie donatie : donatii) {
            System.out.println(donatie);
        }
    }

    public void actualizeazaDonatie(Donatie donatie) {
        donatieRepository.update(donatie);
    }

    public void stergeDonatie(int id) {
        donatieRepository.delete(id);
    }

    public double calculeazaSumaTotala() {
        List<Donatie> donatii = donatieRepository.readAll();

        double sumaTotala = 0;

        for (Donatie donatie : donatii) {
            sumaTotala += donatie.getSuma();
        }

        return sumaTotala;
    }
}